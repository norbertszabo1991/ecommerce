package hu.example.ecommerce.dto;

import java.time.LocalDateTime;
import java.util.List;

public record OrderDTO(
        Long id,
        Long userId,
        String userName,
        LocalDateTime createdAt,
        List<OrderItemDTO> orderItems
) {
}