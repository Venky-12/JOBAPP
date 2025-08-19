package com.projects.reviewms.service;

import com.projects.reviewms.entity.Review;
import org.springframework.http.ResponseEntity;

public interface ReviewService {
    ResponseEntity<?> saveReview(Long companyId, Review review);

    ResponseEntity<?> getReviewById(Long reviewId);

    ResponseEntity<?> getAllReviews(Long companyId);

    ResponseEntity<?> deleteReviewById( Long reviewId);

    ResponseEntity<?> updateReviewById(Long reviewId, Review review);

    Double getAvgRating(Long companyId);
}
