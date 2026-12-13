package com.jeevankumar.dto;

import java.util.List;

public record ProductRatingDto(
        double aveRating,
        List<ReviewDto> reviews,
        String message
) {
    public ProductRatingDto(double aveRating, List<ReviewDto> reviews) {
        this(aveRating, reviews, null);
    }
}
