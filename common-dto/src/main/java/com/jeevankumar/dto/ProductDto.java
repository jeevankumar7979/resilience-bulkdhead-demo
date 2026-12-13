package com.jeevankumar.dto;

public record ProductDto(
        int productId,
        String description,
        double price,
        ProductRatingDto productRatings
) {
}
