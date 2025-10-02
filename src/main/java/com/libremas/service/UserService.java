package com.libremas.service;

import com.libremas.dto.CreateUserRequest;
import com.libremas.dto.UserResponse;
import com.libremas.entity.Role;
import com.libremas.entity.User;
import com.libremas.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

@Service
@Transactional
public class UserService {
    
    @Autowired
    private UserRepository userRepository;
    
    @Autowired
    private PasswordEncoder passwordEncoder;
    
    /**
     * Create a new user
     * @param createUserRequest the user creation request
     * @return UserResponse with the created user data
     * @throws RuntimeException if username or email already exists
     */
    public UserResponse createUser(CreateUserRequest createUserRequest) {
        // Check if username already exists
        if (userRepository.existsByUsername(createUserRequest.getUsername())) {
            throw new RuntimeException("Username is already taken!");
        }
        
        // Check if email already exists
        if (userRepository.existsByEmail(createUserRequest.getEmail())) {
            throw new RuntimeException("Email is already in use!");
        }
        
        // Create new user
        User user = new User();
        user.setUsername(createUserRequest.getUsername());
        user.setEmail(createUserRequest.getEmail());
        user.setPassword(passwordEncoder.encode(createUserRequest.getPassword()));
        user.setFirstName(createUserRequest.getFirstName());
        user.setLastName(createUserRequest.getLastName());
        user.setPhone(createUserRequest.getPhone());
        user.setIsActive(true);
        user.setIsVerified(false);
        
        // Set default role
        Set<Role> roles = new HashSet<>();
        roles.add(Role.ROLE_USER);
        user.setRoles(roles);
        
        // Save user
        User savedUser = userRepository.save(user);
        
        // Convert to response DTO
        return convertToUserResponse(savedUser);
    }
    
    /**
     * Get user by ID
     * @param id the user ID
     * @return UserResponse with the user data
     * @throws RuntimeException if user not found
     */
    @Transactional(readOnly = true)
    public UserResponse getUserById(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found with id: " + id));
        return convertToUserResponse(user);
    }
    
    /**
     * Get user by username
     * @param username the username
     * @return UserResponse with the user data
     * @throws RuntimeException if user not found
     */
    @Transactional(readOnly = true)
    public UserResponse getUserByUsername(String username) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found with username: " + username));
        return convertToUserResponse(user);
    }
    
    /**
     * Get user by email
     * @param email the email
     * @return UserResponse with the user data
     * @throws RuntimeException if user not found
     */
    @Transactional(readOnly = true)
    public UserResponse getUserByEmail(String email) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found with email: " + email));
        return convertToUserResponse(user);
    }
    
    /**
     * Get all users
     * @return List of UserResponse with all users
     */
    @Transactional(readOnly = true)
    public List<UserResponse> getAllUsers() {
        List<User> users = userRepository.findAll();
        return users.stream()
                .map(this::convertToUserResponse)
                .collect(Collectors.toList());
    }
    
    /**
     * Get active users
     * @return List of UserResponse with active users
     */
    @Transactional(readOnly = true)
    public List<UserResponse> getActiveUsers() {
        List<User> users = userRepository.findByIsActive(true);
        return users.stream()
                .map(this::convertToUserResponse)
                .collect(Collectors.toList());
    }
    
    /**
     * Update user
     * @param id the user ID
     * @param createUserRequest the updated user data
     * @return UserResponse with the updated user data
     * @throws RuntimeException if user not found
     */
    public UserResponse updateUser(Long id, CreateUserRequest createUserRequest) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found with id: " + id));
        
        // Check if username is being changed and if it's available
        if (!user.getUsername().equals(createUserRequest.getUsername()) && 
            userRepository.existsByUsername(createUserRequest.getUsername())) {
            throw new RuntimeException("Username is already taken!");
        }
        
        // Check if email is being changed and if it's available
        if (!user.getEmail().equals(createUserRequest.getEmail()) && 
            userRepository.existsByEmail(createUserRequest.getEmail())) {
            throw new RuntimeException("Email is already in use!");
        }
        
        // Update user data
        user.setUsername(createUserRequest.getUsername());
        user.setEmail(createUserRequest.getEmail());
        if (createUserRequest.getPassword() != null && !createUserRequest.getPassword().isEmpty()) {
            user.setPassword(passwordEncoder.encode(createUserRequest.getPassword()));
        }
        user.setFirstName(createUserRequest.getFirstName());
        user.setLastName(createUserRequest.getLastName());
        user.setPhone(createUserRequest.getPhone());
        
        // Save updated user
        User updatedUser = userRepository.save(user);
        
        // Convert to response DTO
        return convertToUserResponse(updatedUser);
    }
    
    /**
     * Delete user
     * @param id the user ID
     * @throws RuntimeException if user not found
     */
    public void deleteUser(Long id) {
        if (!userRepository.existsById(id)) {
            throw new RuntimeException("User not found with id: " + id);
        }
        userRepository.deleteById(id);
    }
    
    /**
     * Activate/Deactivate user
     * @param id the user ID
     * @param isActive the active status
     * @return UserResponse with the updated user data
     * @throws RuntimeException if user not found
     */
    public UserResponse toggleUserStatus(Long id, Boolean isActive) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found with id: " + id));
        
        user.setIsActive(isActive);
        User updatedUser = userRepository.save(user);
        
        return convertToUserResponse(updatedUser);
    }
    
    /**
     * Convert User entity to UserResponse DTO
     * @param user the user entity
     * @return UserResponse DTO
     */
    private UserResponse convertToUserResponse(User user) {
        return new UserResponse(
                user.getId(),
                user.getUsername(),
                user.getEmail(),
                user.getFirstName(),
                user.getLastName(),
                user.getPhone(),
                user.getIsActive(),
                user.getIsVerified(),
                user.getCreatedAt(),
                user.getUpdatedAt(),
                user.getRoles()
        );
    }
}
