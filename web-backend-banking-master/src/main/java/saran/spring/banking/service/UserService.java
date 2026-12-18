package saran.spring.banking.service;

import org.springframework.stereotype.Service;
import saran.spring.banking.dto.UserRequest;
import saran.spring.banking.dto.UserResponse;

import java.util.List;

@Service
public interface UserService {

    UserResponse createUser(UserRequest userRequest);

    List<UserResponse> getAllUser();

    UserResponse getUserById(Long id);

    UserResponse updateUser(Long id, UserRequest userRequest);

    void deleteUser(Long id);
}
