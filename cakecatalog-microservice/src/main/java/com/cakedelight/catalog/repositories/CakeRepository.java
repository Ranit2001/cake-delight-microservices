package com.cakedelight.catalog.repositories;

import com.cakedelight.catalog.models.Cake;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CakeRepository extends JpaRepository<Cake, Long> {

    // All 3 parameters present
    List<Cake> findByNameContainingIgnoreCaseAndPriceBetween(String name, Double minPrice, Double maxPrice);

    // Name + single price bound
    List<Cake> findByNameContainingIgnoreCaseAndPriceGreaterThanEqual(String name, Double minPrice);
    List<Cake> findByNameContainingIgnoreCaseAndPriceLessThanEqual(String name, Double maxPrice);

    // Name only
    List<Cake> findByNameContainingIgnoreCase(String name);

    // Price range variations
    List<Cake> findByPriceBetween(Double minPrice, Double maxPrice);
    List<Cake> findByPriceGreaterThanEqual(Double minPrice);
    List<Cake> findByPriceLessThanEqual(Double maxPrice);
}
