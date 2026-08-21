package com.cakedelight.rating.services;

import com.cakedelight.rating.dtos.CakeRatingSummaryDTO;
import com.cakedelight.rating.dtos.RatingDTO;
import com.cakedelight.rating.models.Rating;
import com.cakedelight.rating.repositories.RatingRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class RatingService {

    @Autowired
    private RatingRepository ratingRepository;

    public RatingDTO submitRating(RatingDTO dto) {
        Rating rating = convertToEntity(dto);
        Rating saved = ratingRepository.save(rating);
        return convertToDTO(saved);
    }

    public List<RatingDTO> getRatingsByCakeId(Long cakeId) {
        return ratingRepository.findByCakeId(cakeId).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public CakeRatingSummaryDTO getRatingSummaryForCake(Long cakeId) {
        Double avgScore = ratingRepository.findAverageScoreByCakeId(cakeId);
        Long totalReviews = ratingRepository.countByCakeId(cakeId);

        double roundedAvg = (avgScore != null) ? Math.round(avgScore * 10.0) / 10.0 : 0.0;
        return new CakeRatingSummaryDTO(cakeId, roundedAvg, totalReviews != null ? totalReviews : 0L);
    }

    private RatingDTO convertToDTO(Rating rating) {
        return new RatingDTO(
                rating.getId(),
                rating.getCakeId(),
                rating.getCustomerName(),
                rating.getScore(),
                rating.getReview(),
                rating.getCreatedAt()
        );
    }

    private Rating convertToEntity(RatingDTO dto) {
        Rating rating = new Rating();
        if (dto.getId() != null) {
            rating.setId(dto.getId());
        }
        rating.setCakeId(dto.getCakeId());
        rating.setCustomerName(dto.getCustomerName());
        rating.setScore(dto.getScore());
        rating.setReview(dto.getReview());
        return rating;
    }
}