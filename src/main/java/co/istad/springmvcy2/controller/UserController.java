package co.istad.springmvcy2.controller;

import co.istad.springmvcy2.dto.CreateUserRequest;
import co.istad.springmvcy2.dto.PatchUserRequest;
import co.istad.springmvcy2.dto.UpdateUserRequest;
import co.istad.springmvcy2.dto.UserResponse;
import co.istad.springmvcy2.model.User;
import co.istad.springmvcy2.repository.UserRepository;
import co.istad.springmvcy2.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @DeleteMapping("{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteById(@PathVariable UUID id){
        userService.deleteById(id);
    }

    @PutMapping("{id}")
    public UserResponse updateById(
            @PathVariable UUID id,
            @RequestBody UpdateUserRequest updateUserRequest){
        return userService.updateById(id, updateUserRequest);
    }

    @PostMapping
    public UserResponse createNewUser (
            @RequestBody @Valid CreateUserRequest createUserRequest){
        return userService.createNew(createUserRequest);
    }

    @GetMapping
    public List<UserResponse> getAllUser(){
        return userService.selectAll();
    }
//
    @GetMapping("{id}")
    public UserResponse getUserById(
            @PathVariable UUID id
    ){
        return userService.getById(id);
    }

    @GetMapping("/paging")
    public Page<UserResponse> getAllWithPaging(
            @RequestParam(defaultValue = "0") int pageNumber,
            @RequestParam(defaultValue = "25") int pageSize)
    {
        return userService.getAllWithPaging(pageNumber, pageSize);
    }
//
//    @PutMapping("{id}")
//    public User updateUser(
//            @RequestBody UpdateUserRequest updateUserRequest,
//            @PathVariable Integer id
//    ){
//        return null;
//    }
//
//    @PatchMapping("{id}")
//    public UserResponse patchById(
//            @RequestBody PatchUserRequest patchUserRequest,
//            @PathVariable Integer id
//    ){
//        return null;
//    }
//
//    @DeleteMapping("{id}")
//    @ResponseStatus(HttpStatus.NO_CONTENT)
//    void  deleteUserById(
//            @PathVariable UUID id
//    ){
//        userService.deleteById(id);
//    }
//
//    @PostMapping
//    @ResponseStatus(HttpStatus.CREATED)
//    public User createNewUser(
//            @RequestBody CreateUserRequest createUserRequest
//    ){
//        return userService.createNewUser(createUserRequest);
//    }
}
