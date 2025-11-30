package com.example.sample.model;

public class Users {
    private Integer id;
    private String username;
    private String password;
    private String email; // 追加フィールド

    // デフォルトコンストラクタ
    public Users() {}

    // 全フィールドを含むコンストラクタ
    public Users(Integer id, String username, String password, String email) {
        this.id = id;
        this.username = username;
        this.password = password;
        this.email = email;
    }

    // 既存のコンストラクタ（互換性のため残す）
    public Users(Integer id, String username, String password) {
        this.id = id;
        this.username = username;
        this.password = password;
    }

    // IDフィールドのゲッター
    public Integer getId() {
        return id;
    }

    // IDフィールドのセッター
    public void setId(Integer id) {
        this.id = id;
    }

    // ユーザー名フィールドのゲッター
    public String getUsername() {
        return username;
    }

    // ユーザー名フィールドのセッター
    public void setUsername(String username) {
        this.username = username;
    }

    // パスワードフィールドのゲッター
    public String getPassword() {
        return password;
    }

    // パスワードフィールドのセッター
    public void setPassword(String password) {
        this.password = password;
    }

    // emailフィールドのゲッター
    public String getEmail() {
        return email;
    }

    // emailフィールドのセッター
    public void setEmail(String email) {
        this.email = email;
    }
}