package co.istad.springmvcy2.service.user;

import co.istad.springmvcy2.dto.user.CreateUserRequest;
import co.istad.springmvcy2.dto.user.PatchUserRequest;
import co.istad.springmvcy2.dto.user.UpdateUserRequest;
import co.istad.springmvcy2.dto.user.UserResponse;
import co.istad.springmvcy2.mapper.user.UserMapper;
import co.istad.springmvcy2.model.Role;
import co.istad.springmvcy2.model.User;
import co.istad.springmvcy2.repository.role.RoleRepository;
import co.istad.springmvcy2.repository.user.UsersRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService{

    private final UsersRepository usersRepository;
    private final RoleRepository roleRepository;
    private final UserMapper userMapper;
    private final PasswordEncoder passwordEncoder;

    @Override
    public UserResponse patchById(PatchUserRequest patchUserRequest, UUID id) {

        User user = usersRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,"User id Not found"));

        userMapper.fromPatchUserRequest(patchUserRequest, user);

        User patchedUser = usersRepository.save(user);

        return userMapper.toUserResponse(patchedUser);
    }

    @Override
    public UserResponse updateUserById(UpdateUserRequest updateUserRequest, UUID id) {
        // TODO:
        // 1. check id user in repo
        User user = usersRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,
                        "User with id: " + id + "not found"));
        // 2. use MapStruct for update all data in User Entity
        userMapper.fromUpdateUserRequest(updateUserRequest, user);
        // 3. Save in database
        User saveUpdateUser = usersRepository.save(user);
        // 4. return Response DTO
        return userMapper.toUserResponse(saveUpdateUser);
    }

    @Override
    public UserResponse getUserById(UUID id) {
        //TODO:
        // 1. check id user in repo
        User user = usersRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "User with id: " + id + "has not been found"));
        // 2. convert user entity -> UserResponse
        return userMapper.toUserResponse(user);
    }

    @Override
    public Page<UserResponse> selectAll(int pageNumber, int pageSize) {
        //TODO:
        // 1. create pageable
        Pageable pageable = PageRequest.of(pageNumber, pageSize, Sort.by("name").descending());
        // 2. download page<User> from Database
        Page<User> users =  usersRepository.findAll(pageable);
        // 3. use .map() with reference methods to convert to page<UserResponse>
        return users.map(userMapper::toUserResponse);
    }

    @Override
    public void deleteById(UUID id) {
        if (!usersRepository.existsById(id)){
            throw new ResponseStatusException(HttpStatus.NOT_FOUND,
                    "User Id Not Found"
                    );
        }
        usersRepository.deleteById(id);
    }

    @Override
    public UserResponse createNewUser(CreateUserRequest createUserRequest) {
        // 1. reject bad case : thinking logic for createUser (like exists userName, email)
        if (usersRepository.existsByUsername(createUserRequest.username())){
            throw new ResponseStatusException(HttpStatus.CONFLICT,
                    "User name already exists"
                    );
        }
        if (usersRepository.existsByEmail(createUserRequest.email())){
            throw new ResponseStatusException(HttpStatus.CONFLICT,
                    "Email already exist"
            );
        }
        // 2. ទាញ Role លំនាំដើម ("USER") ពី Table roles ក្នុង Database
        Role defaultRole = roleRepository.findByName("USER")
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Role USER not found"
                ));

        // 3. Map DTO -> ENTITY រួច Hash Password និងកំណត់ Roles + isActive
        User user = userMapper.fromCreateUserRequest(createUserRequest);
        user.setEncryptedPassword(passwordEncoder.encode(createUserRequest.password()));
        user.setRoles(List.of(defaultRole));
        user.setIsActive(Boolean.TRUE);

        // 4. Save in repository
        User savedUser = usersRepository.save(user);
        // 5. return map Entity -> Response DTO
        return userMapper.toUserResponse(savedUser);
    }
}
