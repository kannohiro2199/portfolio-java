package com.example.sample.service;

import com.example.sample.model.Users;
import com.example.sample.repository.UserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

class UserServiceTest {

    @Mock
    private UserRepository userRepository;

    @Mock
    private PasswordEncoder passwordEncoder;

    @InjectMocks
    private UserService userService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testGetAll() {
        // ユーザーの全データを取得できる
        List<Users> mockUsers = List.of(
                new Users(1, "TestUser1", "password1"), 
                new Users(2, "TestUser2", "password2"));
        when(userRepository.findAll()).thenReturn(mockUsers);

        Iterable<Users> users = userService.getAll();
        assertNotNull(users);
        assertEquals(2, ((List<Users>) users).size());
    }

    @Test
    void testCreateUser() {
        // ユーザーを新規登録できる
        // 登録するパスワードをエンコードできる
        Users user = new Users();
        user.setUsername("TestUser1");
        user.setPassword("password");

        when(passwordEncoder.encode("password")).thenReturn("encodedPassword");
        doNothing().when(userRepository).save(any(Users.class));
        userService.createUser(user);

        assertEquals("encodedPassword", user.getPassword());
        verify(passwordEncoder, times(1)).encode("password");
        verify(userRepository, times(1)).save(user);
    }
}