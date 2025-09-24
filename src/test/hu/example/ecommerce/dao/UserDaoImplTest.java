package hu.example.ecommerce.dao;

import hu.example.ecommerce.dto.UserDTO;
import hu.example.ecommerce.dto.mapper.UserDTOMapper;
import hu.example.ecommerce.model.User;
import hu.example.ecommerce.repository.UserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class UserDaoImplTest {
    @Mock
    private UserRepository userRepository;

    @Mock
    private UserDTOMapper userDTOMapper;

    @InjectMocks
    private UserDaoImpl userDao;

    private UserDTO userDTO;
    private User user;

    @BeforeEach
    public void setup() {
        userDTO = new UserDTO(1L, "testuser", "test@example.com", "pass", LocalDateTime.now());

        user = new User();
        user.setId(1L);
        user.setName("testuser");
        user.setEmail("test@example.com");
    }

    @Test
    public void testSaveUser_ShouldMapAndSaveAndReturnDTO() {
        // Arrange
        when(userDTOMapper.fromDTO(userDTO)).thenReturn(user);
        when(userDTOMapper.toDTO(user)).thenReturn(userDTO);

        // Act
        UserDTO result = userDao.saveUser(userDTO);

        // Assert
        assertNotNull(result);
        assertEquals(userDTO.id(), result.id());
        assertEquals(userDTO.name(), result.name());

        // Verify
        verify(userDTOMapper).fromDTO(userDTO);
        verify(userRepository).save(user);
        verify(userDTOMapper).toDTO(user);
    }

    @Test
    public void testFindById_ShouldFindEntityAndMapToDTO() {
        Long userId = 1L;
        when(userRepository.findById(userId)).thenReturn(user);
        when(userDTOMapper.toDTO(user)).thenReturn(userDTO);


        UserDTO result = userDao.findById(userId);

        // Assert
        assertNotNull(result);
        assertEquals(userDTO.id(), result.id());
        assertEquals(userDTO.name(), result.name());

        // Verify
        verify(userRepository).findById(userId);
        verify(userDTOMapper).toDTO(user);
    }
}