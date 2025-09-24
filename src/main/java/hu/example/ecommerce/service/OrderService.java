package hu.example.ecommerce.service;

import org.openapitools.client.model.Order;
import org.openapitools.client.model.OrderRequest;

public interface OrderService {
    Order findOrderByIdWithItems(Long id);

    Order createOrder(OrderRequest orderRequest);
}
