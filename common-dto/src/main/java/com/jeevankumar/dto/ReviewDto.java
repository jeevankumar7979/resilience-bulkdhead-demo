package com.jeevankumar.dto;

public record ReviewDto(
        String userFirstname,
        String userLastname,
        int productId,
        int rating,
        String comment

) {
}
