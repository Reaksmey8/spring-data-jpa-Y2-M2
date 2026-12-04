package co.istad.springmvcy2.mapper;

import co.istad.springmvcy2.dto.CreateUserRequest;
import co.istad.springmvcy2.dto.PatchUserById;
import co.istad.springmvcy2.dto.UserResponse;
import co.istad.springmvcy2.model.User;
import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

@Mapper(componentModel = "spring")
public interface UserMapper {

//    what is source?
//    what is target?

    // map Entity -> DTO
    UserResponse mapUserToUserResponse(User user);

    User mapUserCreateRequestToUser(CreateUserRequest createUserRequest);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void patchUserFromPatchRequest(PatchUserById patchUserById, @MappingTarget User user);

}
