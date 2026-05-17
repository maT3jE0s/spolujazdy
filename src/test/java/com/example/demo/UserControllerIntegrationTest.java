package com.example.demo;

import com.example.demo.model.User;

import org.junit.jupiter.api.Test;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;

import org.springframework.http.*;

import static org.junit.jupiter.api.Assertions.*;

import java.util.Map;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class UserControllerIntegrationTest {

    @Autowired
    private TestRestTemplate restTemplate;

    /**
     * TC01.1 — Úspešná registrácia
     */
    @Test
    void shouldRegisterUserSuccessfully() {

        Map<String, String> request = Map.of(
                "email", "test@test.com",
                "name", "Tester",
                "password", "123456"
        );

        ResponseEntity<User> response = restTemplate.postForEntity(
                "/api/user/register",
                request,
                User.class
        );

        assertEquals(HttpStatus.OK, response.getStatusCode());

        User user = response.getBody();

        assertNotNull(user);
        assertEquals("test@test.com", user.getEmail());
        assertEquals("Tester", user.getName());

        // password by mal byť null
        assertNull(user.getPassword());
    }

    /**
     * TC01.2 — Registrácia existujúceho emailu
     */
    @Test
    void shouldFailWhenRegisteringExistingEmail() {

        Map<String, String> request = Map.of(
                "email", "existing@test.com",
                "name", "Tester",
                "password", "123456"
        );

        // prvá registrácia
        restTemplate.postForEntity(
                "/api/user/register",
                request,
                User.class
        );

        // druhá registrácia
        ResponseEntity<String> response = restTemplate.postForEntity(
                "/api/user/register",
                request,
                String.class
        );

        assertTrue(response.getStatusCode().is5xxServerError());
    }

    /**
     * TC01.3 — Prihlásenie správnym heslom
     */
    @Test
    void shouldLoginSuccessfully() {

        Map<String, String> registerRequest = Map.of(
                "email", "login@test.com",
                "name", "Tester",
                "password", "123456"
        );

        restTemplate.postForEntity(
                "/api/user/register",
                registerRequest,
                User.class
        );

        Map<String, String> loginRequest = Map.of(
                "email", "login@test.com",
                "password", "123456"
        );

        ResponseEntity<User> response = restTemplate.postForEntity(
                "/api/user/login",
                loginRequest,
                User.class
        );

        assertEquals(HttpStatus.OK, response.getStatusCode());

        User user = response.getBody();

        assertNotNull(user);
        assertEquals("login@test.com", user.getEmail());
    }

    /**
     * TC01.4 — Prihlásenie nesprávnym heslom
     */
    @Test
    void shouldFailLoginWithWrongPassword() {

        Map<String, String> registerRequest = Map.of(
                "email", "wrong@test.com",
                "name", "Tester",
                "password", "123456"
        );

        restTemplate.postForEntity(
                "/api/user/register",
                registerRequest,
                User.class
        );

        Map<String, String> loginRequest = Map.of(
                "email", "wrong@test.com",
                "password", "wrongpassword"
        );

        ResponseEntity<String> response = restTemplate.postForEntity(
                "/api/user/login",
                loginRequest,
                String.class
        );

        assertTrue(response.getStatusCode().is5xxServerError());
    }
}
