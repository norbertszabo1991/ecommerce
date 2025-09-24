package hu.example.ecommerce.dao;

import hu.example.ecommerce.dto.UserDTO;
import hu.example.ecommerce.dto.mapper.UserDTOMapper;
import hu.example.ecommerce.model.User;
import hu.example.ecommerce.repository.UserRepository;
import jakarta.ejb.Stateless;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@Stateless
public class UserDaoImpl implements UserDao {
    @Inject
    private UserRepository userRepository;
    @Inject
    private UserDTOMapper userDTOMapper;

    @Transactional(Transactional.TxType.REQUIRES_NEW)
    public UserDTO saveUser(UserDTO userDTO) {
        User user = userDTOMapper.fromDTO(userDTO);
        userRepository.save(user);
        return userDTOMapper.toDTO(user);
    }


    @Transactional(Transactional.TxType.REQUIRED)
    public UserDTO findById(Long id) {
        User user = userRepository.findById(id);
        return userDTOMapper.toDTO(user);
    }
}
