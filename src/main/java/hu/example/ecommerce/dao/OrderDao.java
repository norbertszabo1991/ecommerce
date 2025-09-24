package hu.example.ecommerce.dao;

import hu.example.ecommerce.dto.OrderDTO;

public interface OrderDao {

    OrderDTO createOrder(OrderDTO orderDTO);

    OrderDTO findOrderById(Long id);
}
