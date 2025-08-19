package com.projects.jobapp.review.service.impl;

import com.projects.jobapp.company.entities.Company;
import com.projects.jobapp.company.repository.CompanyRepository;
import com.projects.jobapp.review.entity.Review;
import com.projects.jobapp.review.repository.ReviewRepository;
import com.projects.jobapp.review.service.ReviewService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.graphql.GraphQlProperties;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class ReviewServiceImpl implements ReviewService {

    @Autowired
    CompanyRepository companyRepository;

    @Autowired
    ReviewRepository reviewRepository;


    @Override
    public ResponseEntity<?> saveReview(Long companyId, Review review) {
        try {
            if (companyId == null) {
                return new ResponseEntity<>("Company ID is null", HttpStatus.BAD_REQUEST);
            }

            Optional<Company> companyOptional = companyRepository.findById(companyId);

            if (companyOptional.isEmpty()) {
                return new ResponseEntity<>("Company not found", HttpStatus.NOT_FOUND);
            }

            Company company = companyOptional.get();
            review.setCompany(company); // Set the relationship

            // Ensure the review list is initialized
            List<Review> reviews = company.getReviews();
            if (reviews == null) {
                reviews = new ArrayList<>();
            }

            reviews.add(review);
            company.setReviews(reviews); // Set back in case it was null

            companyRepository.save(company); // Saves both company and associated reviews if cascade is configured

            return new ResponseEntity<>("Review saved successfully", HttpStatus.OK);

        } catch (Exception ex) {
            return new ResponseEntity<>("An error occurred while saving review", HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }


    @Override
    public ResponseEntity<?> getReview(Long companyId) {
        Optional<Company> company = companyRepository.findById(companyId);
        if(company.isPresent()){
            return new ResponseEntity<>(company.get().getReviews(),HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    public ResponseEntity<?> getReviewById(Long companyId, Long reviewId) {
        Optional<Company> companyOptional = companyRepository.findById(companyId);

        if (companyOptional.isPresent()) {
            Company company = companyOptional.get();
            List<Review> reviews = company.getReviews();

            if (reviews != null && !reviews.isEmpty()) {
                Optional<Review> review = reviews.stream()
                        .filter(r -> r.getId().equals(reviewId))
                        .findFirst();

                if (review.isPresent()) {
                    return new ResponseEntity<>(review.get(), HttpStatus.OK);
                }
            }

            return new ResponseEntity<>("Review not found", HttpStatus.NOT_FOUND);
        }

        return new ResponseEntity<>("Company not found", HttpStatus.NOT_FOUND);
    }


    @Override
    public ResponseEntity<?> deleteReviewById(Long companyId, Long reviewId) {
        if(companyRepository.existsById(companyId) && reviewRepository.existsById(reviewId)) {
            reviewRepository.deleteById(reviewId);
            return new ResponseEntity<>("Review deleted successfully", HttpStatus.OK);
        }return new ResponseEntity<>("Review or company not found",HttpStatus.BAD_REQUEST);
    }

    @Override
    public ResponseEntity<?> updateReviewById(Long companyId, Long reviewId,Review review) {
        Optional<Company> companyOptional = companyRepository.findById(companyId);

        if (companyOptional.isPresent()) {
            Company company = companyOptional.get();
            List<Review> reviews = company.getReviews();

            if (reviews != null && !reviews.isEmpty()) {
                Optional<Review> reviewResponse = reviews.stream()
                        .filter(r -> r.getId().equals(reviewId))
                        .findFirst();

                if (reviewResponse.isPresent()) {
                    Review reviewRes = reviewResponse.get();
                    if(review.getDescription()!=null && !review.getDescription().isEmpty()){
                        reviewRes.setDescription(review.getDescription());
                    }
                    if(review.getTitle()!=null && !review.getTitle().isEmpty()){
                        reviewRes.setTitle(review.getTitle());
                    }
                    if(review.getRating()!=null){
                        reviewRes.setRating(review.getRating());
                    }

                    companyRepository.save(company);
                    return new ResponseEntity<>(reviewResponse.get(), HttpStatus.OK);
                }
            }

            return new ResponseEntity<>("Review not found", HttpStatus.NOT_FOUND);
        }

        return new ResponseEntity<>("Company not found", HttpStatus.NOT_FOUND);
    }
}
