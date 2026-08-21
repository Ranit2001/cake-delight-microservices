package com.cakedelight.rating.models;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "ratings")
public class Rating {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private Long cakeId;

    private String customerName;

    @Column(nullable = false)
    private Integer score; // 1 to 5

    @Column(length = 1000)
    private String review;

    private LocalDateTime createdAt;

    public Rating() {
        this.createdAt = LocalDateTime.now();
    }

    public Rating(Long cakeId, String customerName, Integer score, String review) {
        this.cakeId = cakeId;
        this.customerName = customerName;
        this.score = score;
        this.review = review;
        this.createdAt = LocalDateTime.now();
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
