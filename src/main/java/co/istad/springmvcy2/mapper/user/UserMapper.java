package co.istad.springmvcy2.mapper.user;

import co.istad.springmvcy2.dto.user.CreateUserRequest;
import co.istad.springmvcy2.dto.user.PatchUserRequest;
import co.istad.springmvcy2.dto.user.UpdateUserRequest;
import co.istad.springmvcy2.dto.user.UserResponse;
import co.istad.springmvcy2.model.User;
import org.mapstruct.*;

import java.util.List;

@Mapper(componentModel = "spring")
public interface UserMapper {
    // covert CreateUserRequest -> user Entity for create
    User fromCreateUserRequest (CreateUserRequest createUserRequest);

    // covert User Entity -> UserResponse
    UserResponse toUserResponse(User user);

    // convert List<user> -> List<UserResponse> for read all
    List<UserResponse> toUserResponse(List<User> users);

    // PUT -> (Convert Entity -> DTO)
    void fromUpdateUserRequest(UpdateUserRequest updateUserRequest, @MappingTarget User user);

    // Patch -> (Convert Entity -> DTO)
    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void fromPatchUserRequest(PatchUserRequest patchUserRequest, @MappingTarget User user);
}
