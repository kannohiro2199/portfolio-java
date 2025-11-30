package com.example.sample.repository;

import com.example.sample.model.Users;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class UserRepository {

    private final JdbcTemplate jdbcTemplate;

    public UserRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public List<Users> findAll() {
        String sql = "SELECT * FROM users";
        return jdbcTemplate.query(sql, userRowMapper());
    }

    public Users findByUsername(String username) {
        String sql = "SELECT * FROM users WHERE username = ?";
        return jdbcTemplate.queryForObject(sql, userRowMapper(), username);
    }

    public void save(Users user) {
        // ToDo:Update対応
        String sql = "INSERT INTO users (username, password, email) VALUES (?, ?, ?)";
        // SQL実行
        jdbcTemplate.update(sql, user.getUsername(), user.getPassword(), user.getEmail());
    }

    private RowMapper<Users> userRowMapper() {
        return (rs, rowNum) -> {
            Users user = new Users();
            user.setId(rs.getInt("id"));
            user.setUsername(rs.getString("username"));
            user.setPassword(rs.getString("password"));
            user.setEmail(rs.getString("email"));
            return user;
        };
    }

    //---------------------------追加領域---------------------------
    // 更新メソッド
    public void update(Users user) {
        String sql = "UPDATE users SET password = ?, email = ? WHERE username = ?";
        jdbcTemplate.update(sql, user.getPassword(), user.getEmail(), user.getUsername());
    }
    // IDでの昇順並べかえメソッド
    public List<Users> findAllOrderByIdAsc() {
        String sql = "SELECT * FROM users ORDER BY id ASC";
        return jdbcTemplate.query(sql, userRowMapper());
    }

}
