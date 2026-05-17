package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.model.User;

import java.util.Optional;
import java.util.List;

/**
 * Repository interface for managing {@link User} entities.
 * Provides query methods for retrieving users by email, role and banned status.
 * 
 * @author Matej Mecar
 */
public interface UserRepository extends JpaRepository<User, Long> {

    /**
     * Retrieves a user by their unique email address.
     *
     * @param email email address of the user
     * @return optional containing the user if found
     */
    Optional<User> findByEmail(String email);

    /**
     * Retrieves all users filtered by banned status while excluding a specific role.
     *
     * @param banned whether the user is banned
     * @param role role to exclude from the results
     * @return list of users matching the criteria
     */
    List<User> findByBannedAndRoleNot(boolean banned, User.Role role);
}
