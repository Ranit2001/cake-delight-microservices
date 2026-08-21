package com.cakedelight.catalog.controllers;

import com.cakedelight.catalog.dtos.CakeDTO;
import com.cakedelight.catalog.models.Cake;
import com.cakedelight.catalog.services.CakeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/cakes")
public class CakeController {

    @Autowired
    private CakeService cakeService;

    @PostMapping
    public ResponseEntity<CakeDTO> createCake(@RequestBody CakeDTO cakeDto) {
        CakeDTO savedCake = cakeService.addCake(cakeDto);
        return new ResponseEntity<>(savedCake, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<CakeDTO>> getCakes(
            @RequestParam(required = false) String name,
            @RequestParam(required = false) Double minPrice,
            @RequestParam(required = false) Double maxPrice) {

        return ResponseEntity.ok(cakeService.filterCakes(name, minPrice, maxPrice));
    }

    @GetMapping("/{id}")
    public ResponseEntity<CakeDTO> getCakeById(@PathVariable Long id) {
        return cakeService.getCakeById(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCake(@PathVariable Long id) {
        cakeService.deleteCake(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<Cake> updateCake(@PathVariable Long id, @RequestBody Cake cake) {
        return ResponseEntity.ok(cakeService.updateCake(id, cake));
    }
}