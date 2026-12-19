package co.istad.stockms.service;


import co.istad.stockms.dto.CreateUserRequest;
import co.istad.stockms.dto.PatchUserById;
import co.istad.stockms.dto.UpdateUserRequest;
import co.istad.stockms.dto.UserResponse;
import org.springframework.data.domain.Page;

import java.util.List;
import java.util.UUID;

public interface UserService {
    UserResponse patchUserById(UUID id ,PatchUserById patchUserById);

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

