package com.tekPyramid.BookMyDoctor.service;

import com.tekPyramid.BookMyDoctor.dto.UserDTO;
import com.tekPyramid.BookMyDoctor.entity.User;
import java.util.List;

public interface UserService {
    UserDTO createUser(User user);
    List<UserDTO> getAllUsers();
    UserDTO getUserById(Long id);
    UserDTO updateUser(Long id, User user);
    void deleteUser(Long id);
}
