package com.projects.reviewms.impl;

import com.projects.reviewms.entity.Review;
import com.projects.reviewms.messaging.ReviewMessageProducer;
import com.projects.reviewms.repository.ReviewRepository;
import com.projects.reviewms.service.ReviewService;
import org.apache.logging.log4j.util.Strings;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ReviewServiceImpl implements ReviewService {

    @Autowired
    private ReviewRepository reviewRepository;

    @Autowired
    ReviewMessageProducer reviewMessageProducer;

    @Override
    public ResponseEntity<?> saveReview(Long companyId, Review review) {
        try {
            if (companyId != null) {
                review.setCompanyId(companyId);
                reviewRepository.save(review);
                reviewMessageProducer.senMessage(review);
                return ResponseEntity.ok("Review saved successfully");
            } else {
                return ResponseEntity.badRequest().body("Company ID is required");
            }
        } catch (Exception ex) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("An error occurred while saving review");
        }
    }

    @Override
    public ResponseEntity<?> getReviewById(Long reviewId) {
        Optional<Review> reviews = reviewRepository.findById(reviewId);

       if(reviews.isPresent()){
           return new ResponseEntity<>(reviews.get(),HttpStatus.OK);
       }

        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body("Review not found");
    }

    @Override
    public ResponseEntity<?> getAllReviews(Long companyId) {
        List<Review> reviews = reviewRepository.findByCompanyId(companyId);

        if (reviews.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NO_CONTENT).body("No reviews found");
        }

        return ResponseEntity.ok(reviews);
    }

    @Override
    public ResponseEntity<?> deleteReviewById(Long reviewId) {
        if (reviewRepository.existsById(reviewId)) {
            reviewRepository.deleteById(reviewId);
            return ResponseEntity.ok("Review deleted successfully");
        }

        return ResponseEntity.badRequest().body("Review not found");
    }

    @Override
    public ResponseEntity<?> updateReviewById(Long reviewId, Review review) {
        Review existingReview = reviewRepository.findById(reviewId).orElse(null);

        if (existingReview != null) {
            if (!Strings.isEmpty(review.getTitle())) {
                existingReview.setTitle(review.getTitle());
            }
            if (review.getRating() != null) {
                existingReview.setRating(review.getRating());
            }
            if (!Strings.isEmpty(review.getDescription())) {
                existingReview.setDescription(review.getDescription());
            }
            if (review.getCompanyId() != null) {
                existingReview.setCompanyId(review.getCompanyId());
            }

            reviewRepository.save(existingReview);
            return ResponseEntity.ok("Review updated successfully");
        }

        return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Review not found");
    }

    @Override
    public Double getAvgRating(Long companyId) {
        ResponseEntity<?> response = getAllReviews(companyId);
        if (response.getStatusCode() == HttpStatus.OK && response.getBody() != null) {
            try {
                List<Review> reviewsList = (List<Review>) response.getBody();
                if (reviewsList.isEmpty()) {
                    return 0.0;
                }
                return reviewsList.stream()
                        .mapToDouble(Review::getRating)
                        .average()
                        .orElse(0.0);
            } catch (ClassCastException e) {
                return 0.0;
            }
        }
        return 0.0;
    }

}
