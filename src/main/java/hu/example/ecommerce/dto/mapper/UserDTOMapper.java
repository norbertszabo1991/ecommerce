package hu.example.ecommerce.dto.mapper;

import hu.example.ecommerce.dto.UserDTO;
import hu.example.ecommerce.model.User;
import jakarta.enterprise.context.ApplicationScoped;
import org.openapitools.client.model.UserRequest;

import java.time.LocalDateTime;

//TODO ezt mapstructtal lehetne
@ApplicationScoped
public class UserDTOMapper {

    public UserDTO toDTO(User user) {
        if (user == null) {
            return null;
        }

        return new UserDTO(
                user.getId(),
                user.getName(),
                user.getEmail(),
                user.getPassword(),
                user.getCreatedAt()
        );
    }

    public User fromDTO(UserDTO dto) {
        if (dto == null) {
            return null; // valami failure és exceptionhandler kezelhetné
        }

        User user = new User();
        user.setId(dto.id());
        user.setName(dto.name());
        user.setEmail(dto.email());
        user.setCreatedAt(dto.createdAt());
        user.setPassword(dto.password());

        return user;
    }

    public static UserDTO toDTO(UserRequest request) {
        if (request == null) {
            return null;
        }

        return new UserDTO(
                null, // majd automatikus lesz
                request.getName(),
                request.getEmail(),
                request.getPassword(),
                LocalDateTime.now()
        );
    }
}
