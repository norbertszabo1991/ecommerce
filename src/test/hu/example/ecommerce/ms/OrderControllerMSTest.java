package hu.example.ecommerce.ms;

import hu.example.ecommerce.controller.OrderController;
import hu.example.ecommerce.service.OrderService;
import jakarta.ws.rs.core.Application;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.glassfish.jersey.server.ResourceConfig;
import org.glassfish.jersey.test.JerseyTest;
import org.junit.jupiter.api.Test;
import org.openapitools.client.model.Order;
import org.openapitools.client.model.OrderRequest;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;


public class OrderControllerMSTest extends JerseyTest {
    private OrderService orderServiceMock;

    @Override
    protected Application configure() {
        orderServiceMock = mock(OrderService.class);

        OrderController orderController = new OrderController();
        // Manually inject the mock
        injectField(orderController, "orderService", orderServiceMock);

        return new ResourceConfig()
                .register(orderController);
    }

    private void injectField(Object target, String fieldName, Object value) {
        try {
            var field = target.getClass().getDeclaredField(fieldName);
            field.setAccessible(true);
            field.set(target, value);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Test
    public void testCreateOrder_Success() {
        OrderRequest orderRequest = new OrderRequest();
        Order expectedOrder = new Order();

        when(orderServiceMock.createOrder(any())).thenReturn(expectedOrder);

        Response response = target("/orders")
                .request()
                .post(jakarta.ws.rs.client.Entity.entity(orderRequest, MediaType.APPLICATION_JSON));

        assertEquals(Response.Status.CREATED.getStatusCode(), response.getStatus());
        assertNotNull(response.readEntity(Order.class));
    }

    @Test
    public void testCreateOrder_BadRequest() {
        OrderRequest orderRequest = new OrderRequest();

        when(orderServiceMock.createOrder(any()))
                .thenThrow(new IllegalArgumentException("User or Product not found"));

        Response response = target("/orders")
                .request()
                .post(jakarta.ws.rs.client.Entity.entity(orderRequest, MediaType.APPLICATION_JSON));

        assertEquals(Response.Status.BAD_REQUEST.getStatusCode(), response.getStatus());
        assertTrue(response.readEntity(String.class).contains("User or Product not found"));
    }

    @Test
    public void testGetOrderById_Success() {
        Order order = new Order();
        when(orderServiceMock.findOrderByIdWithItems(1L)).thenReturn(order);

        Response response = target("/orders/1")
                .request()
                .get();

        assertEquals(Response.Status.OK.getStatusCode(), response.getStatus());
        assertNotNull(response.readEntity(Order.class));
    }

    @Test
    public void testGetOrderById_NotFound() {
        when(orderServiceMock.findOrderByIdWithItems(999L)).thenReturn(null);

        Response response = target("/orders/999")
                .request()
                .get();

        assertEquals(Response.Status.NOT_FOUND.getStatusCode(), response.getStatus());
    }
}
