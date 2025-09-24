package hu.example.ecommerce.dto;


import java.time.LocalDateTime;

public record ProductDTO(
        Long id,
        String name,
        String description,
        Double price,
        LocalDateTime createdAt
) {}
