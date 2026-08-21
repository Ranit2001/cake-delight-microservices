package com.cakedelight.rating.dtos;

public class CakeRatingSummaryDTO {

    private Long cakeId;
    private Double averageScore;
    private Long totalReviews;

    public CakeRatingSummaryDTO() {}

    public CakeRatingSummaryDTO(Long cakeId, Double averageScore, Long totalReviews) {
        this.cakeId = cakeId;
        this.averageScore = averageScore;
        this.totalReviews = totalReviews;
    }

    public Long getCakeId() { return cakeId; }
    public void setCakeId(Long cakeId) { this.cakeId = cakeId; }

    public Double getAverageScore() { return averageScore; }
    public void setAverageScore(Double averageScore) { this.averageScore = averageScore; }

    public Long getTotalReviews() { return totalReviews; }
    public void setTotalReviews(Long totalReviews) { this.totalReviews = totalReviews; }

}
