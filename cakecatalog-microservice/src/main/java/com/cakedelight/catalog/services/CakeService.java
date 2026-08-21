package com.cakedelight.catalog.services;

import com.cakedelight.catalog.dtos.CakeDTO;
import com.cakedelight.catalog.models.Cake;
import com.cakedelight.catalog.repositories.CakeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class CakeService {

    @Autowired
    private CakeRepository cakeRepository;

    public CakeDTO addCake(CakeDTO cakeDto) {
        Cake cake = convertToEntity(cakeDto);
        cakeRepository.save(cake);
        return convertToDTO(cake);
    }

    public List<CakeDTO> filterCakes(String name, Double minPrice, Double maxPrice) {
        List<Cake> cakes;

        // Clean empty string inputs to avoid invalid Spring Data JPA queries
        String searchName = (name != null && !name.trim().isEmpty()) ? name.trim() : null;
        boolean hasName = searchName != null;
        boolean hasMin = minPrice != null;
        boolean hasMax = maxPrice != null;

        if (hasName && hasMin && hasMax) {
            cakes = cakeRepository.findByNameContainingIgnoreCaseAndPriceBetween(searchName, minPrice, maxPrice);
        } else if (hasName && hasMin) {
            cakes = cakeRepository.findByNameContainingIgnoreCaseAndPriceGreaterThanEqual(searchName, minPrice);
        } else if (hasName && hasMax) {
            cakes = cakeRepository.findByNameContainingIgnoreCaseAndPriceLessThanEqual(searchName, maxPrice);
        } else if (hasName) {
            cakes = cakeRepository.findByNameContainingIgnoreCase(searchName);
        } else if (hasMin && hasMax) {
            cakes = cakeRepository.findByPriceBetween(minPrice, maxPrice);
        } else if (hasMin) {
            cakes = cakeRepository.findByPriceGreaterThanEqual(minPrice);
        } else if (hasMax) {
            cakes = cakeRepository.findByPriceLessThanEqual(maxPrice);
        } else {
            cakes = cakeRepository.findAll();
        }

        return cakes.stream().map(this::convertToDTO).collect(Collectors.toList());
    }

    public List<CakeDTO> getAllCakes() {
        return cakeRepository.findAll().stream().map(this::convertToDTO).collect(Collectors.toList());
    }

    public Optional<CakeDTO> getCakeById(Long id) {
        return cakeRepository.findById(id).map(this::convertToDTO);
    }

    public void deleteCake(Long id) {
        cakeRepository.deleteById(id);
    }

    public Cake updateCake(Long id, Cake updatedCake) {
        return cakeRepository.findById(id).map(cake -> {
            cake.setName(updatedCake.getName());
            cake.setDescription(updatedCake.getDescription());
            cake.setCategory(updatedCake.getCategory());
            cake.setPrice(updatedCake.getPrice());
            cake.setAvailable(updatedCake.getAvailable());
            cake.setImageUrl(updatedCake.getImageUrl());
            return cakeRepository.save(cake);
        }).orElseThrow(() -> new RuntimeException("Cake not found with id: " + id));
    }

    // --- Entity <-> DTO Mapping Methods ---
    private CakeDTO convertToDTO(Cake cake) {
        return new CakeDTO(
                cake.getId(),
                cake.getName(),
                cake.getDescription(),
                cake.getCategory(),
                cake.getPrice(),
                cake.getAvailable(),
                cake.getImageUrl()
        );
    }

    private Cake convertToEntity(CakeDTO dto) {
        Cake cake = new Cake();
        cake.setId(dto.getId());
        cake.setName(dto.getName());
        cake.setDescription(dto.getDescription());
        cake.setCategory(dto.getCategory());
        cake.setPrice(dto.getPrice());
        cake.setAvailable(dto.getAvailable());
        cake.setImageUrl(dto.getImageUrl());
        return cake;
    }
}