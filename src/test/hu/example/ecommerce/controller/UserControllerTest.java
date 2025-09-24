package hu.example.ecommerce.controller;

import hu.example.ecommerce.dto.UserDTO;
import hu.example.ecommerce.service.UserService;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.core.SecurityContext;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.openapitools.client.model.UserRequest;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

public class UserControllerTest {

    private UserController userController;
    @Mock
    private UserService userService;

    @BeforeEach
    public void setUp() {
        userController = new UserController();
    }

    @Test
    public void testRegisterUser_ReturnsCreatedResponse() {
        UserRequest request = new UserRequest();
        request.setName("testuser");
        request.setEmail("test@example.com");

        UserDTO mockResponse = new UserDTO(1L, "testuser", "test@example.com", "pass", LocalDateTime.now());

        when(userService.register(request)).thenReturn(mockResponse);

        Response response = userController.registerUser(request);

        assertEquals(Response.Status.CREATED.getStatusCode(), response.getStatus());
        assertEquals(mockResponse, response.getEntity());

    }

    @Test
    public void testGetUser_ReturnsOkResponse() {
        Long userId = 1L;
        UserDTO mockUser = new UserDTO(userId, "testuser", null, null, null);


        when(userService.findById(userId)).thenReturn(mockUser);

        SecurityContext mockSecurityContext = mock(SecurityContext.class);

        Response response = userController.getUser(userId, mockSecurityContext);

        assertEquals(Response.Status.OK.getStatusCode(), response.getStatus());
        assertEquals(mockUser, response.getEntity());
    }
}
