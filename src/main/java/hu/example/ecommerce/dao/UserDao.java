package hu.example.ecommerce.dao;

import hu.example.ecommerce.dto.UserDTO;

public interface UserDao {
    UserDTO saveUser(UserDTO userDTO);

    UserDTO findById(Long id);
}
