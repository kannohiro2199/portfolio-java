package com.example.sample.repository;

import com.example.sample.model.Users;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.JdbcTest;
import org.springframework.context.annotation.Import;
import org.springframework.test.context.jdbc.Sql;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@JdbcTest
@Import(UserRepository.class)
@Sql({"/schema.sql", "/data.sql"})
class UserRepositoryTest {

    @Autowired
    private UserRepository userRepository;

    @Test
    void testFindAll() {
        // usersテーブルの全データを取得できる
        List<Users> users = userRepository.findAll();
        assertNotNull(users);
        assertEquals(2, users.size());
    }

    @Test
    void testFindByUsername() {
        // usersテーブルからusernameでデータを抽出できる
        Users users = userRepository.findByUsername("TestUser1");
        assertNotNull(users);
        assertEquals("TestUser1", users.getUsername());
        assertEquals("password1", users.getPassword());
        assertEquals("test1@example.com", users.getEmail());
    }

    @Test
    void testSave() {
        // usersテーブルにデータを追加できる
        Users newUser = new Users(null, "NewUser", "newpassword", "newtest@example.com");
        userRepository.save(newUser);

        Users savedUser = userRepository.findByUsername("NewUser");
        assertNotNull(savedUser);
        assertEquals("NewUser", savedUser.getUsername());
        assertEquals("newpassword", savedUser.getPassword());
        assertEquals("newtest@example.com", savedUser.getEmail());
    }
}