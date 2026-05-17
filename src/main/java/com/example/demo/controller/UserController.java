package com.example.demo.controller;

import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;

import com.example.demo.model.User;
import com.example.demo.service.UserService;

import java.util.Map;

/**
 * REST controller responsible for handling user-related operations.
 * Provides endpoints for registration, login, updates, banning and retrieval.
 * 
 * @author Matej Mecar
 */
@RestController
@RequestMapping("/api/user")
@CrossOrigin(origins = "*")
public class UserController {

    private final UserService userService;

    /**
     * Constructs a new {@code UserController} with the required service.
     *
     * @param userService service handling user logic
     */
    public UserController(UserService userService) {
        this.userService = userService;
    }

    /**
     * Registers a new user.
     *
     * @param body request body containing email, name and password
     * @return created user wrapped in {@link ResponseEntity}
     */
    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody Map<String, String> body) {
        User user = userService.register(
                body.get("email"),
                body.get("name"),
                body.get("password")
        );

        user.setPassword(null);
        return ResponseEntity.ok(user);
    }

    /**
     * Logs in a user.
     *
     * @param body request body containing email and password
     * @return authenticated user wrapped in {@link ResponseEntity}
     */
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Map<String, String> body) {
        User user = userService.login(
                body.get("email"),
                body.get("password")
        );

        if (user.isBanned()) {
            return ResponseEntity.status(403).body("User is banned");
        }

        user.setPassword(null);
        return ResponseEntity.ok(user);
    }

    /**
     * Updates user information.
     *
     * @param updated updated user data
     * @return updated user wrapped in {@link ResponseEntity}
     */
    @PutMapping("/update")
    public ResponseEntity<?> updateUser(@RequestBody User updated) {
        User user = userService.update(updated);
        user.setPassword(null);
        return ResponseEntity.ok(user);
    }

    /**
     * Retrieves a user's name by ID.
     *
     * @param id user ID
     * @return user's name wrapped in {@link ResponseEntity}
     */
    @GetMapping
    public ResponseEntity<?> getUser(@RequestParam Long id) {
        return ResponseEntity.ok(userService.getUsersName(id));
    }

    /**
     * Retrieves all users with optional filtering and pagination.
     *
     * @param page page number
     * @param size page size
     * @param name optional name filter
     * @param role optional role filter
     * @param banned optional banned status filter
     * @return list of users wrapped in {@link ResponseEntity}
     */
    @GetMapping("/all")
    public ResponseEntity<?> getAllUsers(
            @RequestParam int page,
            @RequestParam int size,
            @RequestParam(required = false) String name,
            @RequestParam(required = false) User.Role role,
            @RequestParam(required = false) Boolean banned
    ) {
        return ResponseEntity.ok(
                userService.getUsers(page, size, name, role, banned)
        );
    }

    /**
     * Bans a user by ID.
     *
     * @param id user ID
     * @return empty {@link ResponseEntity} indicating success
     */
    @PostMapping("/ban/{id}")
    public ResponseEntity<?> banUser(@PathVariable Long id) {
        userService.banUser(id);
        return ResponseEntity.ok().build();
    }

    /**
     * Unbans a user by ID.
     *
     * @param id user ID
     * @return empty {@link ResponseEntity} indicating success
     */
    @PostMapping("/unban/{id}")
    public ResponseEntity<?> unbanUser(@PathVariable Long id) {
        userService.unbanUser(id);
        return ResponseEntity.ok().build();
    }

    /**
     * Deletes a user by ID.
     *
     * @param id user ID
     * @return empty {@link ResponseEntity} indicating success
     */
    @PostMapping("/delete/{id}")
    public ResponseEntity<?> deleteUser(@PathVariable Long id) {
        userService.deleteUser(id);
        return ResponseEntity.ok().build();
    }
}
