package com.example.itemmanagement.Controller;

import com.example.itemmanagement.DTO.*;
import com.example.itemmanagement.Service.AuthService;
import com.example.itemmanagement.Service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@CrossOrigin(origins = "http://localhost:5173")
@RestController
@RequestMapping("/auth")
public class UserController {

    private final UserService userService;
    private final AuthService authService;

    public UserController(UserService userService, AuthService authService) {
        this.userService = userService;
        this.authService= authService;
    }

    //ResponseEntity is spring class which allows us to control Response body and Http status
    //ResponseEntity<String> represents the http response , <String> return type must be string format
    @PostMapping("/register")
    public ResponseEntity<String> registerUser(@RequestBody UserRequestDTO user){
         userService.registerUser(
                 user.getFirstName(),
                 user.getLastName(),
                 user.getUsername(),
                 user.getPassword()
                 );
        return ResponseEntity.ok("User registered successfully");
    }

    @PostMapping("/login")
    public AuthResponseDTO login(@RequestBody LoginRequestDTO loginRequestDTO){
        return authService.login(loginRequestDTO.getUsername(),
                loginRequestDTO.getPassword());
    }

    @PostMapping("/refresh")
    public RefreshTokenResponseDTO authRefresh(@RequestBody RefreshTokenRequestDTO refreshTokenRequestDTO){
        return authService.refreshAccessToken(refreshTokenRequestDTO.getRefreshToken());
    }

    @PostMapping("/logout")
    public void logout(@RequestBody RefreshTokenRequestDTO refreshTokenRequestDTO){
         authService.logout(refreshTokenRequestDTO.getRefreshToken());
    }
}
