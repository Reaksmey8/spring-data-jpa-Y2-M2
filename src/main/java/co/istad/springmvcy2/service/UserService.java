package co.istad.springmvcy2.service;


import co.istad.springmvcy2.dto.CreateUserRequest;
import co.istad.springmvcy2.dto.UpdateUserRequest;
import co.istad.springmvcy2.dto.UserResponse;
import co.istad.springmvcy2.model.User;
import org.springframework.data.domain.Page;

import java.util.List;
import java.util.UUID;

public interface UserService {

    void deleteById(UUID id);

    UserResponse updateById( UUID id, UpdateUserRequest updateUserRequest);

    UserResponse createNew(CreateUserRequest createUserRequest);

    List<UserResponse> selectAll();

    UserResponse getById(UUID id);

    Page<UserResponse> getAllWithPaging(int pageNumber, int pageSize);


//
//    void deleteById(UUID id);
//
//    User createNewUser(CreateUserRequest createUserRequest);

}

