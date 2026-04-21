package com.ecommerce.user.service;



import com.ecommerce.user.dto.request.UserRequest;
import com.ecommerce.user.dto.response.UserResponse;

import java.util.List;
import java.util.Optional;

public interface UserService {
    List<UserResponse> fetchAll();

    void addUsers(UserRequest userRequest);

    Optional<UserResponse> fetchUser(Long id);
    boolean updateUser(Long id, UserRequest updatedUserRequest);
}
