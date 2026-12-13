package com.jeevankumar.controller;

import com.jeevankumar.dto.ProductRatingDto;
import com.jeevankumar.dto.ReviewDto;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/ratings")
public class RatingController {
    private static final Map<Integer, List<ReviewDto>> REVIEWS = Map.of(
            1, List.of(
                    new ReviewDto("Jeevan", "Kumar", 1, 5, "Excellent"),
                    new ReviewDto("Abhi", "Ram", 1, 4, "Decent")
            ),
            2, List.of(
                    new ReviewDto("Hello", "World", 2, 3, "Average"),
                    new ReviewDto("Hello", "World", 2, 4, "Bad")
            ),
            3, List.of()
    );

    @GetMapping("/{productId}")
    public ProductRatingDto ratings(@PathVariable("productId") int productId) throws InterruptedException {
        Thread.sleep(1000);
        var reviews = REVIEWS.getOrDefault(productId, List.of());
        var avg = reviews.stream().mapToInt(ReviewDto::rating).average().orElse(0.0);
        return new ProductRatingDto(avg,reviews);
    }
}
