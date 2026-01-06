package com.example.cloud_gateway_service_java.filter;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import reactor.core.publisher.Mono;

@Configuration
public class RequestHeaderLoggingFilter {

    private static final Logger log =
            LoggerFactory.getLogger(RequestHeaderLoggingFilter.class);

    @Bean
    public GlobalFilter logHeaders() {

        return (exchange, chain) -> {

            // -------- REQUEST HEADERS --------
            String firstRequest =
                    exchange.getRequest().getHeaders().getFirst("first-request");

            String secondRequest =
                    exchange.getRequest().getHeaders().getFirst("second-request");

            if (firstRequest != null) {
                log.info("First-Request Header: {}", firstRequest);
            }

            if (secondRequest != null) {
                log.info("Second-Request Header: {}", secondRequest);
            }

            // -------- RESPONSE HEADERS (AFTER RESPONSE) --------
            return chain.filter(exchange)
                    .then(Mono.fromRunnable(() -> {

                        String firstResponse =
                                exchange.getResponse()
                                        .getHeaders()
                                        .getFirst("first-response");

                        String secondResponse =
                                exchange.getResponse()
                                        .getHeaders()
                                        .getFirst("second-response");

                        if (firstResponse != null) {
                            log.info("First-Response Header: {}", firstResponse);
                        }

                        if (secondResponse != null) {
                            log.info("Second-Response Header: {}", secondResponse);
                        }
                    }));
        };
    }
}
