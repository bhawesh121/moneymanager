package com.moneymanager.gatewayserver;

import io.github.resilience4j.circuitbreaker.CircuitBreakerConfig;
import io.github.resilience4j.timelimiter.TimeLimiterConfig;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.circuitbreaker.resilience4j.ReactiveResilience4JCircuitBreakerFactory;
import org.springframework.cloud.circuitbreaker.resilience4j.Resilience4JConfigBuilder;
import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.http.HttpMethod;
import org.springframework.cloud.client.circuitbreaker.Customizer;


import java.time.Duration;
import java.time.LocalDateTime;

@SpringBootApplication
public class GatewayserverApplication {

	public static void main(String[] args) {
		SpringApplication.run(GatewayserverApplication.class, args);
	}

    @Bean
    public RouteLocator moneyMangerRouteLocator(RouteLocatorBuilder builder) {
        return builder.routes()
                .route(
                    p -> p
                            .path("/moneymanager/accounts/**")
                            .filters(f -> f.rewritePath("/moneymanager/accounts/(?<segment>.*)","/${segment}")
                                    .addResponseHeader("X-RESPONSE-TIME", LocalDateTime.now().toString())
//                                    .circuitBreaker(config -> config.setName("applicationCircuitBreaker")
//                                            .setFallbackUri("forward:/contactSupport")))
                                            .retry(retryConfig -> retryConfig.setRetries(3)
                                                .setMethods(HttpMethod.GET)
                                                .setBackoff(Duration.ofMillis(100),Duration.ofMillis(1000),2,true)))
                            .uri("lb://ACCOUNTS")
                )
                .route(
                        p -> p
                                .path("/moneymanager/loans/**")
                                .filters(f -> f.rewritePath("/moneymanager/loans/(?<segment>.*)","/${segment}")
                                        .addResponseHeader("X-RESPONSE-TIME", LocalDateTime.now().toString())
                                        .retry(retryConfig -> retryConfig.setRetries(3)
                                                .setMethods(HttpMethod.GET)
                                                .setBackoff(Duration.ofMillis(100),Duration.ofMillis(1000),2,true)))
                                .uri("lb://LOANS")
                ).route(
                        p -> p
                                .path("/moneymanager/cards/**")
                                .filters(f -> f.rewritePath("/moneymanager/cards/(?<segment>.*)","/${segment}")
                                        .addResponseHeader("X-RESPONSE-TIME", LocalDateTime.now().toString())
                                )
                                .uri("lb://CARDS")
                ).build();
    }


//                        p -> p
//                                .path("/moneymanager/cards/**")
//                                .filters(f -> f.rewritePath("/moneymanager/cards/(?<segment>.*)","/${segment}")
//                                        .addResponseHeader("X-RESPONSE-TIME", LocalDateTime.now().toString())
//                                        .requestRateLimiter(rateConfig -> rateConfig.setRateLimiter(redisRateLimiter())
//                                                .setKeyResolver(userKeyResolver())))
//                                .uri("lb://CARDS")
    @Bean
    public Customizer<ReactiveResilience4JCircuitBreakerFactory> defaultCustomizer() {
        return factory -> factory.configureDefault(id -> new Resilience4JConfigBuilder(id)
                .circuitBreakerConfig(CircuitBreakerConfig.ofDefaults())
                .timeLimiterConfig(TimeLimiterConfig.custom().timeoutDuration(Duration.ofSeconds(4)).build()).build());
    }
//
//    @Bean
//    public RedisRateLimiter redisRateLimiter() {
//        return new RedisRateLimiter(1,1,1);
//    }
//
//    @Bean
//    public KeyResolver userKeyResolver() {
//        return exchange -> Mono.justOrEmpty(exchange.getRequest().getQueryParams().getFirst("user")).defaultIfEmpty("anonymous");
//    }
}
