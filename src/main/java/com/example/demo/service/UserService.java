package com.example.demo.service;

import org.springframework.stereotype.Service;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import com.example.demo.model.Ride;
import com.example.demo.model.User;
import com.example.demo.repository.*;

import java.util.List;

/**
 * Service responsible for handling user-related business logic.
 * Provides operations for registration, authentication, updating user data,
 * retrieving users, banning, unbanning and deleting users.
 * 
 * @author Matej Mecar
 */
@Service
public class UserService {

    private final UserRepository userRepository;
    private final RideRepository rideRepository;
    private final ReservationRepository reservationRepository;
    private final BCryptPasswordEncoder passwordEncoder;

    /**
     * Constructs a new {@code UserService} with required repositories and encoder.
     *
     * @param userRepository repository for user data
     * @param rideRepository repository for ride data
     * @param reservationRepository repository for reservation data
     * @param passwordEncoder encoder for hashing passwords
     */
    public UserService(
            UserRepository userRepository,
            RideRepository rideRepository,
            ReservationRepository reservationRepository,
            BCryptPasswordEncoder passwordEncoder
    ) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.rideRepository = rideRepository;
        this.reservationRepository = reservationRepository;
    }

    /**
     * Registers a new user if the email is not already taken.
     *
     * @param email user email
     * @param name user name
     * @param password raw password
     * @return created user
     * @throws RuntimeException if the email already exists
     */
    public User register(String email, String name, String password) {
        if (userRepository.findByEmail(email).isPresent()) {
            throw new RuntimeException("Email already exists");
        }

        User user = User.builder()
                .email(email)
                .name(name)
                .password(passwordEncoder.encode(password))
                .build();

        return userRepository.save(user);
    }

    /**
     * Authenticates a user by email and password.
     *
     * @param email user email
     * @param password raw password
     * @return authenticated user
     * @throws RuntimeException if credentials are invalid
     */
    public User login(String email, String password) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Invalid credentials"));

        if (!passwordEncoder.matches(password, user.getPassword())) {
            throw new RuntimeException("Invalid credentials");
        }

        return user;
    }

    /**
     * Updates user information with non-null fields from the provided object.
     *
     * @param updated user object containing updated fields
     * @return updated user entity
     * @throws RuntimeException if the user is not found
     */
    public User update(User updated) {
        User user = userRepository.findById(updated.getId())
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (updated.getName() != null) user.setName(updated.getName());
        if (updated.getEmail() != null) user.setEmail(updated.getEmail());
        if (updated.getPhone() != null) user.setPhone(updated.getPhone());
        if (updated.getRole() != null) user.setRole(updated.getRole());
        if (updated.getPhoto() != null) user.setPhoto(updated.getPhoto());

        return userRepository.save(user);
    }

    /**
     * Retrieves a user by ID.
     *
     * @param id user ID
     * @return user entity
     * @throws RuntimeException if the user is not found
     */
    public User getUsersName(Long id) {
        return userRepository.findById(id).orElseThrow();
    }

    /**
     * Retrieves users with optional filtering and pagination.
     *
     * @param page page number (0-based)
     * @param size number of items per page
     * @param name optional name prefix filter
     * @param role optional role filter
     * @param banned optional banned filter
     * @return paginated and filtered list of users
     */
    public List<User> getUsers(int page, int size, String name, User.Role role, Boolean banned) {
        List<User> users;

        if (banned != null) {
            users = userRepository.findByBannedAndRoleNot(banned, User.Role.ADMIN);
        } else {
            users = userRepository.findAll()
                    .stream()
                    .filter(u -> u.getRole() != User.Role.ADMIN)
                    .toList();
        }

        if (name != null && !name.isEmpty()) {
            users = users.stream()
                    .filter(u -> u.getName().toLowerCase().startsWith(name.toLowerCase()))
                    .toList();
        }

        if (role != null) {
            users = users.stream()
                    .filter(u -> u.getRole().equals(role))
                    .toList();
        }

        int start = page * size;
        int end = Math.min(start + size, users.size());

        if (start >= users.size()) {
            return List.of();
        }

        return users.subList(start, end);
    }

    /**
     * Bans a user by setting their banned flag to {@code true}.
     *
     * @param id user ID
     * @throws RuntimeException if the user is not found
     */
    public void banUser(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));

        user.setBanned(true);
        userRepository.save(user);
    }

    /**
     * Unbans a user by setting their banned flag to {@code false}.
     *
     * @param id user ID
     * @throws RuntimeException if the user is not found
     */
    public void unbanUser(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));

        user.setBanned(false);
        userRepository.save(user);
    }

    /**
     * Deletes a user and all associated data.
     *
     * @param id user ID
     * @throws RuntimeException if the user is not found
     */
    public void deleteUser(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));

        reservationRepository.deleteByPassengerId(id);

        List<Ride> rides = rideRepository.findByDriverId(id);

        for (Ride ride : rides) {
            reservationRepository.deleteByRideId(ride.getId());
        }

        rideRepository.deleteByDriverId(id);
        userRepository.delete(user);
    }
}
