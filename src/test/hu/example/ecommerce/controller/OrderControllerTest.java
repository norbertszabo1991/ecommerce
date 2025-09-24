package hu.example.ecommerce.controller;

import hu.example.ecommerce.service.OrderService;
import jakarta.ws.rs.core.Response;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.openapitools.client.model.Order;
import org.openapitools.client.model.OrderRequest;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;

class OrderControllerTest {

    @InjectMocks
    private OrderController orderController;

    @Mock
    private OrderService orderService;

    @BeforeEach
    public void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    public void testCreateOrder_Success() {
        OrderRequest request = new OrderRequest();
        Order order = new Order();
        when(orderService.createOrder(request)).thenReturn(order);
        Response response = orderController.createOrder(request);

        assertEquals(Response.Status.CREATED.getStatusCode(), response.getStatus());
        assertEquals(order, response.getEntity());
    }

    @Test
    public void testCreateOrder_UserOrProductNotFound() {
        OrderRequest request = new OrderRequest();
        when(orderService.createOrder(request)).thenThrow(new IllegalArgumentException("User or Product not found"));

        Response response = orderController.createOrder(request);

        assertEquals(Response.Status.BAD_REQUEST.getStatusCode(), response.getStatus());
        assertEquals("User or Product not found", response.getEntity());
    }

    @Test
    public void testGetOrderById_Success() {
        Long orderId = 1L;
        Order order = new Order();
        when(orderService.findOrderByIdWithItems(orderId)).thenReturn(order);

        Response response = orderController.getOrderById(orderId);

        assertEquals(Response.Status.OK.getStatusCode(), response.getStatus());
        assertEquals(order, response.getEntity());
    }

    @Test
    public void testGetOrderById_NotFound() {
        Long orderId = 999L;
        when(orderService.findOrderByIdWithItems(orderId)).thenReturn(null);

        Response response = orderController.getOrderById(orderId);


        assertEquals(Response.Status.NOT_FOUND.getStatusCode(), response.getStatus());
    }
}