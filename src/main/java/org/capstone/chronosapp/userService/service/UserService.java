package org.capstone.chronosapp.userService.service;

import org.capstone.chronosapp.userService.DTO.UserDTO;
import org.capstone.chronosapp.userService.Exception.DuplicateUserException;
import org.capstone.chronosapp.userService.Exception.InvalidUserFoundException;
import org.capstone.chronosapp.userService.config.JwtUtil;
import org.capstone.chronosapp.userService.entities.User;
import org.capstone.chronosapp.userService.entities.UserRole;
import org.capstone.chronosapp.userService.entities.VerificationToken;
import org.capstone.chronosapp.userService.repository.UserRepository;
import org.capstone.chronosapp.userService.repository.VerificationTokenRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalTime;
import java.util.UUID;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private VerificationTokenRepository verificationTokenRepository;

    @Value("${server.base.url}")
    private String serverBaseUrl;

    @Autowired
    PasswordEncoder passwordEncoder;

    public String register(UserDTO userDTO) throws DuplicateUserException {
        User duplicateUser = userRepository.findByUsername(userDTO.getUsername());

        if(duplicateUser != null) {
            throw new DuplicateUserException("User already exists");
        }

        User user = new User(userDTO.getUsername(),
                passwordEncoder.encode(userDTO.getPassword()),
                false, UserRole.USER);



        userRepository.save(user);

        // need verification token generation and sending logic here to the mail
        String token = UUID.randomUUID().toString();
        String tokenUrl = serverBaseUrl + "/auth/verify?token=" + token;
        System.out.println(tokenUrl);
        VerificationToken verificationToken = new VerificationToken(token, user.getId(),
                LocalTime.now().plusHours(12));
        verificationTokenRepository.save(verificationToken);

        return token;
    }

    public String login(String username, String password) throws InvalidUserFoundException{
        User user = userRepository.findByUsername(username);

        if(user == null) {
            throw new InvalidUserFoundException( "User not found.");
        }

        if(!user.isVerified()) {
            throw new InvalidUserFoundException( "User not verified.");
        }

        if(!passwordEncoder.matches(password, user.getPassword())) {
            throw new InvalidUserFoundException( "Password is incorrect.");
        }

        return JwtUtil.generateJwtToken(user);
    }

    public String verify(String token) {
        VerificationToken verificationToken = verificationTokenRepository.findByToken(token);
        if (verificationToken != null && verificationToken.getExpiryDate().isBefore(LocalTime.now())) {
            User user = userRepository.findById(verificationToken.getUserId()).orElse(null);
            if (user != null) {
                user.setVerified(true);
                userRepository.save(user);
                verificationTokenRepository.delete(verificationToken);
                return "User verified successfully";
            }
        }
        return "Invalid or expired token";
    }
}
