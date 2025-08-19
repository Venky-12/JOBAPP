package com.projects.jobapp.review.controller;

import com.projects.jobapp.review.entity.Review;
import com.projects.jobapp.review.service.ReviewService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/company/review")
public class ReviewController {

    @Autowired
    ReviewService reviewService;

    @PostMapping("/{companyId}/review")
    public ResponseEntity<?> saveReview(@PathVariable Long companyId, @RequestBody Review review){
        return reviewService.saveReview(companyId,review);
    }

    @GetMapping("/{companyId}/reviews")
    public ResponseEntity<?> getReviews(@PathVariable Long companyId){
        return reviewService.getReview(companyId);
    }

    @GetMapping("/{companyId}/review/{reviewId}")
    public ResponseEntity<?> getReviewById(@PathVariable Long companyId,@PathVariable Long reviewId){
        return reviewService.getReviewById(companyId,reviewId);
    }

    @PutMapping("/{companyId}/review/{reviewId}")
    public ResponseEntity<?> updateReviewById(@PathVariable Long companyId,@PathVariable Long reviewId,@RequestBody Review review){
        return reviewService.updateReviewById(companyId,reviewId,review);
    }

    @DeleteMapping("/{companyId}/review/{reviewId}")
    public ResponseEntity<?> deleteReviewById(@PathVariable Long companyId,@PathVariable Long reviewId){
        return reviewService.deleteReviewById(companyId,reviewId);
    }


}
