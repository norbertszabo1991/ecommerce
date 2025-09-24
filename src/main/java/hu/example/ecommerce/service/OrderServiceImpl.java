package hu.example.ecommerce.service;

import hu.example.ecommerce.dao.OrderDao;
import hu.example.ecommerce.dto.mapper.OrderDTOMapper;
import jakarta.ejb.Stateless;
import jakarta.inject.Inject;
import org.openapitools.client.model.Order;
import org.openapitools.client.model.OrderRequest;

@Stateless
public class OrderServiceImpl implements OrderService {
    @Inject
    private OrderDao orderDao;
    @Inject
    private OrderDTOMapper orderDTOMapper;

    @Override
    public Order findOrderByIdWithItems(Long id) {
        return orderDTOMapper.toOrder(orderDao.findOrderById(id));
    }

    @Override
    public Order createOrder(OrderRequest orderRequest) {
        return orderDTOMapper.toOrder(orderDao.createOrder(orderDTOMapper.fromOrderRequest(orderRequest)));
    }
}
