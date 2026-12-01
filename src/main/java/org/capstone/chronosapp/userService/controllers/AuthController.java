package org.capstone.chronosapp.userService.controllers;

import org.capstone.chronosapp.userService.DTO.UserDTO;
import org.capstone.chronosapp.userService.Exception.DuplicateUserException;
import org.capstone.chronosapp.userService.Exception.InvalidUserFoundException;
import org.capstone.chronosapp.userService.entities.VerificationToken;
import org.capstone.chronosapp.userService.service.UserService;
import org.capstone.chronosapp.userService.service.VerificationTokenService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired
    private UserService userService;

    @Autowired
    private VerificationTokenService verificationTokenService;

    @PostMapping("/register")
    public ResponseEntity<Map<String, String>> register(@RequestBody UserDTO userDTO) throws DuplicateUserException {
        return ResponseEntity.ok(Map.of("Token", userService.register(userDTO)));
    }

    @PostMapping("/login")
    public ResponseEntity<Map<String, String>> login(@RequestParam(value = "username") String username, @RequestParam(value = "password") String password) throws InvalidUserFoundException {
        return ResponseEntity.ok(Map.of("Token", userService.login(username, password)));
    }

    @PostMapping("/verify")
    public ResponseEntity<Map<String, String>> verify(@RequestParam(value = "token") String token) {
        return ResponseEntity.ok(Map.of("Status", userService.verify(token)));
    }

    @GetMapping("/token/{userId}")
    public ResponseEntity<Map<String, VerificationToken>> getToken(@PathVariable Long userId){
        VerificationToken token = verificationTokenService.getVerificationTokenByUserId(userId);
        return ResponseEntity.ok(Map.of("Token", token));
    }
}