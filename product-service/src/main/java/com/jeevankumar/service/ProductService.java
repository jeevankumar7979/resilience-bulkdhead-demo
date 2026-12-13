package com.jeevankumar.service;

import com.jeevankumar.client.RatingClient;
import com.jeevankumar.dto.ProductDto;
import com.jeevankumar.dto.ProductRatingDto;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductService {
    private final List<ProductDto> CATALOG = List.of(
            new ProductDto(1, "Blood On The Dance Floor", 12.45, null),
            new ProductDto(2, "Bad", 9.99, null),
            new ProductDto(3, "Dangerous", 11.25, null)
    );

    private final RatingClient ratingClient;

    public ProductService(RatingClient ratingClient) {
        this.ratingClient = ratingClient;
    }

    public List<ProductDto> getAllProducts() {
        return CATALOG;
    }

    public Optional<ProductDto> getProductById(int productId) {
        return CATALOG.stream()
                .filter(p -> p.productId() == productId)
                .findFirst()
                .map(p -> new ProductDto(p.productId(), p.description(), p.price(),
                        ratingClient.getRating(productId)));
    }
}
