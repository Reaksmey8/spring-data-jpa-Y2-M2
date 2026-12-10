package co.istad.springmvcy2.service;

import co.istad.springmvcy2.dto.CreateUserRequest;
import co.istad.springmvcy2.dto.PatchUserById;
import co.istad.springmvcy2.dto.UpdateUserRequest;
import co.istad.springmvcy2.dto.UserResponse;
import co.istad.springmvcy2.mapper.UserMapper;
import co.istad.springmvcy2.model.User;
import co.istad.springmvcy2.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.UUID;

import static org.springframework.data.jpa.domain.AbstractPersistable_.id;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService{

    private final UserRepository userRepository;
    private final UserMapper userMapper;

    @Override
    public UserResponse patchUserById(UUID id, PatchUserById patchUserById) {

        User user = userRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "User with id not found"));

        if (patchUserById.name() != null) {
            user.setName(patchUserById.name().trim());
        }
        if (patchUserById.isActive() != null) {
            user.setIsActive(patchUserById.isActive());
        }

        userMapper.patchUserFromPatchRequest(patchUserById, user);

        // save
        User patchUser = userRepository.save(user);

        return userMapper.mapUserToUserResponse(patchUser);
    }

    @Override
    public void deleteById(UUID id) {

        User deleteUser = userRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found"));

        userRepository.delete(deleteUser);
    }

    @Override
    public UserResponse updateById(UUID id, UpdateUserRequest updateUserRequest) {
        // Validate user id
        User updateUser = userRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found"));

        // transfer or map dto to entity
        updateUser.setName(updateUserRequest.name());
        updateUser.setIsActive(updateUserRequest.isActive());

        User updatedUser = userRepository.save(updateUser);

        return userMapper.mapUserToUserResponse(updatedUser);
    }

    @Override
    public UserResponse createNew(CreateUserRequest createUserRequest) {

        if (userRepository.findByUsernameIgnoreCase(createUserRequest.username())){
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Username already exist");
        }

        // Validate username
//        userRepository.findByUsername(createUserRequest.username())
//                .ifPresent(user -> {
//                    throw new ResponseStatusException(HttpStatus.CONFLICT, "Username already exists");
//                });
        // more better logic
//        String username = createUserRequest.username().trim();
//        userRepository.findByUsernameIgnoreCase(createUserRequest.username())
//                .ifPresent(user -> {
//                    throw new ResponseStatusException(HttpStatus.CONFLICT, "Username already exists");
//                });

        // Validate password
        if (!createUserRequest.password().equals(createUserRequest.confirmPassword())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                    "Password and confirm password do not match");
        }


        // transfer or map dto to entity
        User user = userMapper.mapUserCreateRequestToUser(createUserRequest);
        user.setIsActive(true);

        // save in db
       User savedUser = userRepository.save(user);

        // response as DTO

        return userMapper.mapUserToUserResponse(savedUser);
    }

    @Override
    public Page<UserResponse> getAllWithPaging(int pageNumber, int pageSize) {

        Pageable pageable = PageRequest.of(pageNumber, pageSize);

        return userRepository.findAll(pageable)
                .map(userMapper::mapUserToUserResponse);
    }

    @Override
    public List<UserResponse> selectAll() {
        return userRepository.findAll()
                .stream()
                .map(userMapper::mapUserToUserResponse)
                .toList();
    }

    @Override
    public UserResponse getById(UUID id) {
        return userRepository.findById(id)
                .map(userMapper::mapUserToUserResponse)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,
                        "User with id: " + id + " not found"));
    }

}
