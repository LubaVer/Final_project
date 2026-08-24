package com.example.desk.utils;

import com.example.desk.pages.AuthPage;

public class UserService {

    private final AuthPage authPage;

    public UserService(AuthPage authPage) {
        this.authPage = authPage;
    }

    public User registerNewUser() {
        User user = new User(DataGenerator.uniqueEmail(), DataGenerator.password());
        authPage.openRegistration();
        authPage.register(user.getEmail(), user.getPassword());
        return user;
    }
}