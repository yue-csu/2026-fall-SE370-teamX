package controller;

import model.User;
import service.AuthService;

public class LoginController {

    private AuthService authService;

    public LoginController(AuthService authService) {
        this.authService = authService;
    }

    // Returns the logged-in User instead of only true/false
    public User login(String email, String password) {
        return authService.authenticate(email, password);
    }
}