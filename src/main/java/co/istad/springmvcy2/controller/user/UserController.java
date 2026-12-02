package co.istad.springmvcy2.controller.user;

import co.istad.springmvcy2.dto.user.CreateUserRequest;
import co.istad.springmvcy2.dto.user.PatchUserRequest;
import co.istad.springmvcy2.dto.user.UpdateUserRequest;
import co.istad.springmvcy2.dto.user.UserResponse;
import co.istad.springmvcy2.service.user.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/v1/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @PatchMapping("{id}")
    public UserResponse patchById(
            @RequestBody PatchUserRequest patchUserRequest,
            @PathVariable UUID id)
    {
        return userService.patchById(patchUserRequest, id);
    }

    @PutMapping("{id}")
    public UserResponse updateUserById(
            @RequestBody UpdateUserRequest updateUserRequest,
            @PathVariable UUID id)
    {
        return userService.updateUserById(updateUserRequest, id);
    }

    @GetMapping("{id}")
    public UserResponse getUserById(
            @PathVariable UUID id)
    {
        return userService.getUserById(id);
    }

    @GetMapping
    public Page<UserResponse> selectAll(
            @RequestParam(defaultValue = "0") int pageNumber,
            @RequestParam(defaultValue = "25") int pageSize
    )
    {
        return userService.selectAll(pageNumber, pageSize);
    }

    @DeleteMapping("{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteById(@PathVariable UUID id){
        userService.deleteById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public UserResponse createNewUser(
            @RequestBody CreateUserRequest createUserRequest
    ){
        return userService.createNewUser(createUserRequest);
    }

}
