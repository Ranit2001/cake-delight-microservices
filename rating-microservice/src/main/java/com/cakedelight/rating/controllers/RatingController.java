package com.cakedelight.rating.controllers;

import com.cakedelight.rating.dtos.CakeRatingSummaryDTO;
import com.cakedelight.rating.dtos.RatingDTO;
import com.cakedelight.rating.services.RatingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/ratings")
public class RatingController {

    @Autowired
    private RatingService ratingService;

    @PostMapping
    public ResponseEntity<RatingDTO> submitRating(@RequestBody RatingDTO ratingDTO){
        RatingDTO created = ratingService.submitRating(ratingDTO);
        return new ResponseEntity<>(created, HttpStatus.CREATED);
    }

    @GetMapping("/cake/{cakeId}")
    public ResponseEntity<List<RatingDTO>> getRatingsForCake(@PathVariable Long cakeId) {
        return ResponseEntity.ok(ratingService.getRatingsByCakeId(cakeId));
    }

    @GetMapping("/cake/{cakeId}/summary")
    public ResponseEntity<CakeRatingSummaryDTO> getRatingSummaryForCake(@PathVariable Long cakeId) {
        return ResponseEntity.ok(ratingService.getRatingSummaryForCake(cakeId));
    }

}
