package com.example.sample.controller;

import com.example.sample.model.Users;
import com.example.sample.service.UserService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.security.servlet.SecurityAutoConfiguration;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.context.junit.jupiter.SpringExtension;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;

import java.util.List;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@ExtendWith(SpringExtension.class)
@WebMvcTest(value = UserController.class, excludeAutoConfiguration = SecurityAutoConfiguration.class)
class UserControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private UserService userService; 

    @Test
    void testListUsers() throws Exception {
        // /usersにGETリクエストするとユーザー一覧が表示できる
        List<Users> users = List.of(
                new Users(1, "TestUser1", "password1", "user1@example.com"), 
                new Users(2, "TestUser2", "password2", "user2@example.com"));
        when(userService.getAllOrderByIdAsc()).thenReturn(users);
        mockMvc.perform(MockMvcRequestBuilders.get("/users"))
                .andExpect(status().isOk())
                .andExpect(view().name("users"))
                .andExpect(model().attributeExists("users"))
                .andExpect(model().attribute("users", users));
    }

    @Test
    void testRegisterPage() throws Exception {
        // /registerにGETリクエストするとユーザー登録画面が表示できる
        mockMvc.perform(MockMvcRequestBuilders.get("/register"))
                .andExpect(status().isOk())
                .andExpect(view().name("register"));
    }

    @Test
    void testRegisterUser() throws Exception {
        // /registerにPOSTリクエストで登録データを送信すると、登録処理が実行され、
        // ユーザー一覧画面にリダイレクトされる
        mockMvc.perform(MockMvcRequestBuilders.post("/register")
                        .param("username", "Alice")
                        .param("password", "password123")
                        .param("email", "email@example.com"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/users"));

        Mockito.verify(userService, Mockito.times(1)).createUser(Mockito.any(Users.class));
    }
}
