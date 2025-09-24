package hu.example.ecommerce.service;

import hu.example.ecommerce.dao.UserDao;
import hu.example.ecommerce.dto.UserDTO;
import hu.example.ecommerce.dto.mapper.UserDTOMapper;
import jakarta.ejb.Stateless;
import jakarta.inject.Inject;
import org.openapitools.client.model.UserRequest;

@Stateless
public class UserServiceImpl implements UserService {
    @Inject
    private UserDao userDao;

    @Inject
    private UserDTOMapper userDTOMapper;

    public UserDTO register(UserRequest userRequest) {
        return userDao.saveUser(userDTOMapper.toDTO(userRequest));
    }

    public UserDTO findById(Long id) {
        return userDao.findById(id);
    }
}
