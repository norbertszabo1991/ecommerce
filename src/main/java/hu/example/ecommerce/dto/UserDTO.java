package hu.example.ecommerce.dto;
import com.fasterxml.jackson.annotation.JsonIgnore;

import java.time.LocalDateTime;
public record UserDTO(
        Long id,
        String name,
        String email,
        @JsonIgnore
        String password,
        LocalDateTime createdAt
) {}
