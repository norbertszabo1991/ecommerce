package hu.example.ecommerce.dto.mapper;

import hu.example.ecommerce.dto.OrderDTO;
import hu.example.ecommerce.dto.OrderItemDTO;
import hu.example.ecommerce.model.Order;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import org.openapitools.client.model.OrderRequest;

import java.time.OffsetDateTime;
import java.time.ZoneOffset;
import java.util.List;
import java.util.stream.Collectors;

@ApplicationScoped
public class OrderDTOMapper {
    @Inject
    private OrderItemDTOMapper orderItemDTOMapper;

    public OrderDTO toDTO(Order order) {
        if (order == null) return null;

        List<OrderItemDTO> itemDTOs = order.getOrderItems()
                .stream()
                .map(orderItem -> orderItemDTOMapper.toDTO(orderItem))
                .collect(Collectors.toList());

        return new OrderDTO(
                order.getId(),
                order.getUser().getId(),
                order.getUser().getName(),
                order.getCreatedAt(),
                itemDTOs
        );
    }

    public OrderDTO fromOrderRequest(OrderRequest orderRequest) {
        if (orderRequest == null) return null;

        List<OrderItemDTO> itemDTOs = orderRequest.getItems().stream()
                .map(orderItemRequest -> orderItemDTOMapper.fromOrderItemRequest(orderItemRequest))
                .collect(Collectors.toList());

        return new OrderDTO(
                null,
                orderRequest.getUserId().longValue(),
                null,
                null,
                itemDTOs
        );
    }

    public org.openapitools.client.model.Order toOrder(OrderDTO dto) {
        if (dto == null) {
            return null;
        }

        org.openapitools.client.model.Order order = new org.openapitools.client.model.Order();

        if (dto.id() != null) {
            order.setId(dto.id().intValue());
        }

        if (dto.userId() != null) {
            order.setUserId(dto.userId().intValue());
        }

        if (dto.createdAt() != null) {
            OffsetDateTime offsetDateTime = dto.createdAt().atOffset(ZoneOffset.UTC);
            order.setCreatedAt(offsetDateTime);
        }

        if (dto.orderItems() != null) {
            List<org.openapitools.client.model.OrderItem> items = dto.orderItems().stream()
                    .map(orderItemDTO -> orderItemDTOMapper.toOrderItem(orderItemDTO, dto.id().intValue()))
                    .toList();
            order.setItems(items);
        }

        return order;
    }
}
