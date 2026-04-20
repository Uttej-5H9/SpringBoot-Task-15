package Springboot.Task_15.controller;

import Springboot.Task_15.dto.UserDTO;
import Springboot.Task_15.entity.User;
import Springboot.Task_15.service.UserService;
import Springboot.Task_15.util.ApiResponseWrapper;
import Springboot.Task_15.util.UserMapper;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@Tag(name = "User APIs", description = "Operations related to users")
@RestController
@RequestMapping("/api/v1/users")
public class UserController {

    private final UserService service;

    public UserController(UserService service) {
        this.service = service;
    }

    @PostMapping
    @Operation(summary = "Create a new user")
    @ApiResponse(responseCode = "200", description = "User created successfully")
    public ResponseEntity<ApiResponseWrapper<UserDTO>> createUser(@RequestBody UserDTO dto) {
        User saved = service.saveUser(dto);
        UserDTO responseDto = UserMapper.toDto(saved);
        return ResponseEntity.ok(new ApiResponseWrapper<UserDTO>(true, "User created", responseDto));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get user by ID")
    public ResponseEntity<ApiResponseWrapper<UserDTO>> getUserById(@PathVariable Long id) {
        return service.getUserById(id)
                .map(user -> ResponseEntity.ok(
                        new ApiResponseWrapper<UserDTO>(true, "User found", UserMapper.toDto(user))
                ))
                .orElse(ResponseEntity.ok(
                        new ApiResponseWrapper<UserDTO>(false, "User not found", null)
                ));
    }

    @GetMapping
    @Operation(summary = "Get all users")
    public ResponseEntity<ApiResponseWrapper<List<UserDTO>>> getAllUsers() {
        List<UserDTO> users = service.getAllUsers()
                .stream()
                .map(UserMapper::toDto)
                .collect(Collectors.toList());
        return ResponseEntity.ok(new ApiResponseWrapper<List<UserDTO>>(true, "Users retrieved", users));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update user by ID")
    public ResponseEntity<ApiResponseWrapper<UserDTO>> updateUser(@PathVariable Long id, @RequestBody UserDTO dto) {
        User updated = service.updateUser(id, dto);
        return ResponseEntity.ok(new ApiResponseWrapper<UserDTO>(true, "User updated", UserMapper.toDto(updated)));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete user by ID")
    public ResponseEntity<ApiResponseWrapper<Void>> deleteUser(@PathVariable Long id) {
        service.deleteUser(id);
        return ResponseEntity.ok(new ApiResponseWrapper<Void>(true, "User deleted", null));
    }
}
