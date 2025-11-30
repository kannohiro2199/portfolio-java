package com.example.sample.service;

import com.example.sample.model.Users;
import com.example.sample.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserService(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public Iterable<Users> getAll() {
        return userRepository.findAll();
    }

    public void createUser(Users user) {
        String encodedPassword = passwordEncoder.encode(user.getPassword());
        user.setPassword(encodedPassword);
        userRepository.save(user);
    }

    // ---------------------------追加領域---------------------------
    // ユーザー情報を更新するメソッド
    public void updateUser(String username, String password, String email) {
        // ユーザー名からユーザーを取得
        Users user = userRepository.findByUsername(username);
        // ユーザーが存在する場合に更新を行う
        if (user != null) {
            // emailを更新
            user.setEmail(email);
            // パスワードをエンコードしてから更新
            String encodedPassword = passwordEncoder.encode(password);
            user.setPassword(encodedPassword);
            userRepository.update(user);
        }
    }
    // IDでの昇順並べかえメソッド
    public Iterable<Users> getAllOrderByIdAsc() {
        return userRepository.findAllOrderByIdAsc();
    }
}
