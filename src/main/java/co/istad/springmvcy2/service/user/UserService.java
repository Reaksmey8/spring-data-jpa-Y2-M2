package co.istad.springmvcy2.service.user;


import co.istad.springmvcy2.dto.user.CreateUserRequest;
import co.istad.springmvcy2.dto.user.PatchUserRequest;
import co.istad.springmvcy2.dto.user.UpdateUserRequest;
import co.istad.springmvcy2.dto.user.UserResponse;
import org.springframework.data.domain.Page;

import java.util.UUID;

public interface UserService {

    public UserResponse patchById(PatchUserRequest patchUserRequest, UUID id);

    Page<UserResponse> selectAll(int pageNumber, int pageSize);

    public UserResponse getUserById(UUID id);

    public void deleteById(UUID id);

    UserResponse createNewUser(CreateUserRequest createUserRequest);

    UserResponse updateUserById(UpdateUserRequest updateUserRequest, UUID id);

}

