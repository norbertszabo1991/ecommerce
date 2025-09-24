package hu.example.ecommerce.dto.mapper;

import hu.example.ecommerce.dto.OrderItemDTO;
import hu.example.ecommerce.model.OrderItem;
import jakarta.enterprise.context.ApplicationScoped;
import org.openapitools.client.model.OrderItemRequest;

@ApplicationScoped
public class OrderItemDTOMapper {
    public static OrderItemDTO toDTO(OrderItem item) {
        return new OrderItemDTO(
                item.getId(),
                item.getProduct().getId(),
                item.getProduct().getName(),
                item.getQuantity(),
                item.getPrice()
        );
    }


    public OrderItemDTO fromOrderItemRequest(OrderItemRequest req) {
        if (req == null) return null;

        return new OrderItemDTO(
                null,
                req.getProductId().longValue(),
                null,
                req.getQuantity(),
                req.getPrice().doubleValue()
        );
    }

    public org.openapitools.client.model.OrderItem toOrderItem(OrderItemDTO dto, int orderId) {
        if (dto == null) {
            return null;
        }

        org.openapitools.client.model.OrderItem item = new org.openapitools.client.model.OrderItem();
        item.setId(dto.id().intValue());
        item.setPrice(dto.price().floatValue());
        item.setOrderId(orderId);
        item.setQuantity(dto.quantity());
        item.setProductId(dto.productId().intValue());
        return item;
    }
}
