package com.microservices.accounts.controller;

import com.microservices.accounts.dto.CustomerDetailsDto;
import com.microservices.accounts.dto.ErrorResponseDto;
import com.microservices.accounts.service.ICustomerService;
import io.github.resilience4j.retry.annotation.Retry;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.concurrent.TimeoutException;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api")
@Validated
@Tag(
        name="CRUD REST APIs for Accounts in MoneyManager",
        description = "CRUD REST APIs in MoneyManager to CREATE,UPDATE,FETCH and DELETE account details"
)
public class CustomerController {

    private final ICustomerService customerService;

    private static final Logger logger = LoggerFactory.getLogger(CustomerController.class);


    @Operation(
            summary = "Fetch Customer REST API",
            description = "REST API to fetch  Customer &  Account,Cards and Loans inside MoneyManager"
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "201",
                    description = "HTTP Status code"
            ),
            @ApiResponse(
                    responseCode = "500",
                    description = "HTTP Status Internal Server Error",
                    content = @Content(
                            schema = @Schema(implementation = ErrorResponseDto.class)
                    )
            )
    })

    @Retry(name="CardsRetry",fallbackMethod = "cardsFallback")
    @GetMapping("/fetchCustomerDetails")
    public ResponseEntity<CustomerDetailsDto> fetchCustomerDetails(@RequestHeader("moneymanager-correlation-id")
                                                                       String correlationId,
                                                                   @RequestParam String mobileNumber) throws TimeoutException {
//        logger.debug("calling fetchCustomerDetails");
//        throw new java.util.concurrent.TimeoutException("Simulated Timeout");//
        logger.debug("fetchCustomerDetails method start");
        CustomerDetailsDto customerDetailsDto = customerService.fetchCustomerDetails(correlationId,mobileNumber);
        logger.debug("fetchCustomerDetails method end");
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(customerDetailsDto);
    }

    public ResponseEntity<String> cardsFallback(String correlationId, String mobileNumber, Throwable throwable) {
        logger.info("Fallback logic executed");
        return ResponseEntity.ok("Fallback response");
    }
}
