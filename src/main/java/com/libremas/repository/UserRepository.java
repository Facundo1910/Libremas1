package com.libremas.repository;

import com.libremas.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    
    /**
     * Find user by username
     * @param username the username to search for
     * @return Optional containing the user if found
     */
    Optional<User> findByUsername(String username);
    
    /**
     * Find user by email
     * @param email the email to search for
     * @return Optional containing the user if found
     */
    Optional<User> findByEmail(String email);
    
    /**
     * Check if username exists
     * @param username the username to check
     * @return true if username exists, false otherwise
     */
    boolean existsByUsername(String username);
    
    /**
     * Check if email exists
     * @param email the email to check
     * @return true if email exists, false otherwise
     */
    boolean existsByEmail(String email);
    
    /**
     * Find user by username or email
     * @param username the username to search for
     * @param email the email to search for
     * @return Optional containing the user if found
     */
    @Query("SELECT u FROM User u WHERE u.username = :username OR u.email = :email")
    Optional<User> findByUsernameOrEmail(@Param("username") String username, @Param("email") String email);
    
    /**
     * Find active users
     * @param isActive the active status
     * @return List of active users
     */
    @Query("SELECT u FROM User u WHERE u.isActive = :isActive")
    java.util.List<User> findByIsActive(@Param("isActive") Boolean isActive);
    
    /**
     * Find verified users
     * @param isVerified the verified status
     * @return List of verified users
     */
    @Query("SELECT u FROM User u WHERE u.isVerified = :isVerified")
    java.util.List<User> findByIsVerified(@Param("isVerified") Boolean isVerified);
}
