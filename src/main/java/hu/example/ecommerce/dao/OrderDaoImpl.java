package hu.example.ecommerce.dao;

import hu.example.ecommerce.dto.OrderDTO;
import hu.example.ecommerce.dto.mapper.OrderDTOMapper;
import hu.example.ecommerce.model.Order;
import hu.example.ecommerce.model.OrderItem;
import hu.example.ecommerce.model.Product;
import hu.example.ecommerce.model.User;
import hu.example.ecommerce.repository.OrderRepository;
import hu.example.ecommerce.repository.ProductRepository;
import hu.example.ecommerce.repository.UserRepository;
import jakarta.ejb.Stateless;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

import java.util.ArrayList;
import java.util.List;

@Stateless
public class OrderDaoImpl implements OrderDao {
    @Inject
    private OrderRepository orderRepository;
    @Inject
    private OrderDTOMapper orderDTOMapper;
    @Inject
    private UserRepository userRepository;

    @Inject
    private ProductRepository productRepository;

    @Transactional(Transactional.TxType.REQUIRES_NEW)
    @Override
    public OrderDTO createOrder(OrderDTO orderDTO) {
        User user = userRepository.findById(orderDTO.id());
        Order order = new Order();
        List<OrderItem> items = new ArrayList<>();
        orderDTO.orderItems().forEach(itemDTO -> {
            Product productById = productRepository.findById(itemDTO.id());
            OrderItem orderItem = new OrderItem();
            orderItem.setOrder(order);
            orderItem.setPrice(itemDTO.price());
            orderItem.setQuantity(orderItem.getQuantity());
            orderItem.setProduct(productById);
            items.add(orderItem);
        });
        order.setOrderItems(items);
        order.setUser(user);

        orderRepository.save(order);
        return orderDTOMapper.toDTO(order);
    }

    @Override
    public OrderDTO findOrderById(Long id) {
        return orderDTOMapper.toDTO(orderRepository.findById(id));
    }
}
