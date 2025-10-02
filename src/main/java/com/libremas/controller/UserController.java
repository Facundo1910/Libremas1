package com.libremas.controller;

import com.libremas.dto.ApiResponse;
import com.libremas.dto.CreateUserRequest;
import com.libremas.dto.UserResponse;
import com.libremas.service.UserService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
@CrossOrigin(origins = "*")
public class UserController {
    
    @Autowired
    private UserService userService;
    
    /**
     * Create a new user
     * @param createUserRequest the user creation request
     * @return ResponseEntity with the created user data
     */
    @PostMapping
    public ResponseEntity<ApiResponse<UserResponse>> createUser(@Valid @RequestBody CreateUserRequest createUserRequest) {
        try {
            UserResponse userResponse = userService.createUser(createUserRequest);
            ApiResponse<UserResponse> response = ApiResponse.success("User created successfully", userResponse);
            return ResponseEntity.status(HttpStatus.CREATED).body(response);
        } catch (RuntimeException e) {
            ApiResponse<UserResponse> response = ApiResponse.error(e.getMessage());
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
        }
    }
    
    /**
     * Get user by ID
     * @param id the user ID
     * @return ResponseEntity with the user data
     */
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<UserResponse>> getUserById(@PathVariable Long id) {
        try {
            UserResponse userResponse = userService.getUserById(id);
            ApiResponse<UserResponse> response = ApiResponse.success("User retrieved successfully", userResponse);
            return ResponseEntity.ok(response);
        } catch (RuntimeException e) {
            ApiResponse<UserResponse> response = ApiResponse.error(e.getMessage());
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
        }
    }
    
    /**
     * Get user by username
     * @param username the username
     * @return ResponseEntity with the user data
     */
    @GetMapping("/username/{username}")
    public ResponseEntity<ApiResponse<UserResponse>> getUserByUsername(@PathVariable String username) {
        try {
            UserResponse userResponse = userService.getUserByUsername(username);
            ApiResponse<UserResponse> response = ApiResponse.success("User retrieved successfully", userResponse);
            return ResponseEntity.ok(response);
        } catch (RuntimeException e) {
            ApiResponse<UserResponse> response = ApiResponse.error(e.getMessage());
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
        }
    }
    
    /**
     * Get user by email
     * @param email the email
     * @return ResponseEntity with the user data
     */
    @GetMapping("/email/{email}")
    public ResponseEntity<ApiResponse<UserResponse>> getUserByEmail(@PathVariable String email) {
        try {
            UserResponse userResponse = userService.getUserByEmail(email);
            ApiResponse<UserResponse> response = ApiResponse.success("User retrieved successfully", userResponse);
            return ResponseEntity.ok(response);
        } catch (RuntimeException e) {
            ApiResponse<UserResponse> response = ApiResponse.error(e.getMessage());
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
        }
    }
    
    /**
     * Get all users
     * @return ResponseEntity with all users
     */
    @GetMapping
    public ResponseEntity<ApiResponse<List<UserResponse>>> getAllUsers() {
        try {
            List<UserResponse> users = userService.getAllUsers();
            ApiResponse<List<UserResponse>> response = ApiResponse.success("Users retrieved successfully", users);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            ApiResponse<List<UserResponse>> response = ApiResponse.error("Error retrieving users: " + e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
    }
    
    /**
     * Get active users
     * @return ResponseEntity with active users
     */
    @GetMapping("/active")
    public ResponseEntity<ApiResponse<List<UserResponse>>> getActiveUsers() {
        try {
            List<UserResponse> users = userService.getActiveUsers();
            ApiResponse<List<UserResponse>> response = ApiResponse.success("Active users retrieved successfully", users);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            ApiResponse<List<UserResponse>> response = ApiResponse.error("Error retrieving active users: " + e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
    }
    
    /**
     * Update user
     * @param id the user ID
     * @param createUserRequest the updated user data
     * @return ResponseEntity with the updated user data
     */
    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<UserResponse>> updateUser(@PathVariable Long id, 
                                                               @Valid @RequestBody CreateUserRequest createUserRequest) {
        try {
            UserResponse userResponse = userService.updateUser(id, createUserRequest);
            ApiResponse<UserResponse> response = ApiResponse.success("User updated successfully", userResponse);
            return ResponseEntity.ok(response);
        } catch (RuntimeException e) {
            ApiResponse<UserResponse> response = ApiResponse.error(e.getMessage());
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
        }
    }
    
    /**
     * Delete user
     * @param id the user ID
     * @return ResponseEntity with success message
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> deleteUser(@PathVariable Long id) {
        try {
            userService.deleteUser(id);
            ApiResponse<Void> response = ApiResponse.success("User deleted successfully");
            return ResponseEntity.ok(response);
        } catch (RuntimeException e) {
            ApiResponse<Void> response = ApiResponse.error(e.getMessage());
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
        }
    }
    
    /**
     * Toggle user status (activate/deactivate)
     * @param id the user ID
     * @param isActive the active status
     * @return ResponseEntity with the updated user data
     */
    @PatchMapping("/{id}/status")
    public ResponseEntity<ApiResponse<UserResponse>> toggleUserStatus(@PathVariable Long id, 
                                                                     @RequestParam Boolean isActive) {
        try {
            UserResponse userResponse = userService.toggleUserStatus(id, isActive);
            String message = isActive ? "User activated successfully" : "User deactivated successfully";
            ApiResponse<UserResponse> response = ApiResponse.success(message, userResponse);
            return ResponseEntity.ok(response);
        } catch (RuntimeException e) {
            ApiResponse<UserResponse> response = ApiResponse.error(e.getMessage());
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
        }
    }
}
