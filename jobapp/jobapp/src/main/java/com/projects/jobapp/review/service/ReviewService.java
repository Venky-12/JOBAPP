package com.projects.jobapp.review.service;

import com.projects.jobapp.review.entity.Review;
import org.springframework.http.ResponseEntity;

public interface ReviewService {
    ResponseEntity<?> saveReview(Long companyId, Review review);

    ResponseEntity<?> getReview(Long companyId);

    ResponseEntity<?> getReviewById(Long companyId, Long reviewId);

    ResponseEntity<?> deleteReviewById(Long companyId, Long reviewId);

    ResponseEntity<?> updateReviewById(Long companyId, Long reviewId, Review review);
}
