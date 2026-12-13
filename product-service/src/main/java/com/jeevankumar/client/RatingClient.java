package com.jeevankumar.client;

import com.jeevankumar.dto.ProductRatingDto;
import io.github.resilience4j.bulkhead.annotation.Bulkhead;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.ratelimiter.annotation.RateLimiter;
import io.github.resilience4j.retry.annotation.Retry;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.client.JdkClientHttpRequestFactory;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

import java.net.http.HttpClient;
import java.time.Duration;
import java.util.List;

@Component
public class RatingClient {
    private static final Logger log = LoggerFactory.getLogger(RatingClient.class);

    private final RestClient restClient;

    public RatingClient(
            @Value("${rating-service.url}") String baseUrl,
            @Value("${http.client.connect-timeout:2s}") Duration connectTimeout,
            @Value("${http.client.read-timeout:5s}") Duration readTimeout) {
        var requestFactory = new JdkClientHttpRequestFactory(
                HttpClient.newBuilder().connectTimeout(connectTimeout).build());
        requestFactory.setReadTimeout(readTimeout);
        this.restClient = RestClient.builder().baseUrl(baseUrl).requestFactory(requestFactory).build();
    }

    @Bulkhead(name = "ratingService")
    @Retry(name = "ratingService", fallbackMethod = "ratingFallback")
    @CircuitBreaker(name = "ratingService")
    @RateLimiter(name = "ratingService", fallbackMethod = "ratingFallback")
    public ProductRatingDto getRating(int productId) {
        return restClient.get()
                .uri("/ratings/{productId}", productId)
                .retrieve()
                .body(ProductRatingDto.class);
    }

    // Runs when retries are exhausted or the bulkhead is full.
    public ProductRatingDto ratingFallback(int productId, Exception ex) {
        log.warn("Rating unavailable for product {} ({}), returning product without rating",
                productId, ex.getClass().getSimpleName());
        return new ProductRatingDto(0.0, List.of(), "rating-service are temporarily unavailable");
    }

}
