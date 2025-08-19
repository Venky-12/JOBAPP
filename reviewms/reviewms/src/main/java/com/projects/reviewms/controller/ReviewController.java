package com.projects.reviewms.controller;


import com.projects.reviewms.entity.Review;
import com.projects.reviewms.messaging.ReviewMessageProducer;
import com.projects.reviewms.service.ReviewService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/reviews")
public class ReviewController {

    @Autowired
    ReviewService reviewService;





    @PostMapping
    public ResponseEntity<?> saveReview(@RequestParam("companyId") Long companyId, @RequestBody Review review){
        return reviewService.saveReview(companyId,review);
    }


    @GetMapping("/{reviewId}")
    public ResponseEntity<?> getReviewById(@PathVariable Long reviewId){
        return reviewService.getReviewById(reviewId);
    }

    @GetMapping
    public ResponseEntity<?> getAllReviews(@RequestParam("companyId") Long companyId){
        return  reviewService.getAllReviews(companyId);
    }

    @PutMapping("/{reviewId}")
    public ResponseEntity<?> updateReviewById(@PathVariable Long reviewId,@RequestBody Review review){
        return reviewService.updateReviewById(reviewId,review);
    }

    @DeleteMapping("/{reviewId}")
    public ResponseEntity<?> deleteReviewById(@PathVariable Long reviewId){
        return reviewService.deleteReviewById(reviewId);
    }

    @GetMapping("/getAvgRatingForCompany")
    public Double getAverageRating(@RequestParam("companyId") Long companyId){
        return reviewService.getAvgRating(companyId);
    }


}
