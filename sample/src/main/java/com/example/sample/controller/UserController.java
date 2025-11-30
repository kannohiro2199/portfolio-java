package com.example.sample.controller;

import com.example.sample.model.Users;
import com.example.sample.service.UserService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Controller
public class UserController {

    private static final Logger logger = LoggerFactory.getLogger(UserController.class);

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/users")
    public String listUsers(Model model) {
        logger.debug("users");
        model.addAttribute("users", userService.getAllOrderByIdAsc());
        return "users";
    }

    @GetMapping("/register")
    public String register() {
        logger.debug("register");
        return "register";
    }

    @PostMapping("/register")
    public String registerUser(@RequestParam String username, @RequestParam String password, @RequestParam String email, Model model) {
        logger.debug("registerUser");
        Users user = new Users();
        user.setUsername(username);
        user.setPassword(password);
        user.setEmail(email);
        userService.createUser(user);
        return "redirect:/users";
    }

    @GetMapping("/changeuserinfo") 
    public String changeUser() {
        logger.debug("changeUserInfo");
        return "changeuserinfo";
    }

    @PostMapping("/changeuserinfo")
    public String changeUserInfo(@RequestParam String username, @RequestParam String password, @RequestParam String email, Model model) {
        logger.debug("changeUserInfo");
        userService.updateUser(username, password, email);
        return "redirect:/users";
    }
}
