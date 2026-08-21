package com.cakedelight.rating.dtos;

import java.time.LocalDateTime;

public class RatingDTO {

    private Long id;
    private Long cakeId;
    private String customerName;
    private Integer score; // 1 to 5 stars
    private String review;
    private LocalDateTime createdAt;

    public RatingDTO() {}

    public RatingDTO(Long id, Long cakeId, String customerName, Integer score, String review, LocalDateTime createdAt) {
        this.id = id;
        this.cakeId = cakeId;
        this.customerName = customerName;
        this.score = score;
        this.review = review;
        this.createdAt = createdAt;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getCakeId() { return cakeId; }
    public void setCakeId(Long cakeId) { this.cakeId = cakeId; }

    public String getCustomerName() { return customerName; }
    public void setCustomerName(String customerName) { this.customerName = customerName; }

    public Integer getScore() { return score; }
    public void setScore(Integer score) { this.score = score; }

    public String getReview() { return review; }
    public void setReview(String review) { this.review = review; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

}
