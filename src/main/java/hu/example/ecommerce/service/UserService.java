package hu.example.ecommerce.service;


import hu.example.ecommerce.dto.UserDTO;
import org.openapitools.client.model.UserRequest;

public interface UserService {
    UserDTO register(UserRequest userDto);
    UserDTO findById(Long id);
}
