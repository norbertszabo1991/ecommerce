package hu.example.ecommerce.service;

import hu.example.ecommerce.dao.UserDao;
import hu.example.ecommerce.dto.UserDTO;
import hu.example.ecommerce.dto.mapper.UserDTOMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.openapitools.client.model.UserRequest;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class UserServiceImplTest {
    @Mock
    private UserDao userDao;

    @Mock
    private UserDTOMapper userDTOMapper;

    @InjectMocks
    private UserServiceImpl userService;

    private UserRequest userRequest;
    private UserDTO userDTO;

    @BeforeEach
    public void setUp() {
        userRequest = new UserRequest();
        userRequest.setName("john");
        userRequest.setEmail("john@example.com");
        userDTO = new UserDTO(1L, "john", "john@example.com", "pass", LocalDateTime.now());
    }

    @Test
    public void testRegister_ShouldReturnSavedUserDTO() {
        when(userDTOMapper.toDTO(userRequest)).thenReturn(userDTO);
        when(userDao.saveUser(userDTO)).thenReturn(userDTO);

        UserDTO result = userService.register(userRequest);

        assertNotNull(result);
        assertEquals(userDTO.id(), result.id());
        assertEquals(userDTO.name(), result.name());
        assertEquals(userDTO.email(), result.email());

        verify(userDTOMapper, times(1)).toDTO(userRequest);
        verify(userDao, times(1)).saveUser(userDTO);
    }

    @Test
    public void testFindById_ShouldReturnUserDTO() {
        Long userId = 1L;
        when(userDao.findById(userId)).thenReturn(userDTO);
        UserDTO result = userService.findById(userId);


        assertNotNull(result);
        assertEquals(userId, result.id());


        verify(userDao, times(1)).findById(userId);
    }
}