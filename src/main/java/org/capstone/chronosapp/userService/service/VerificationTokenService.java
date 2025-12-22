package org.capstone.chronosapp.userService.service;

import org.capstone.chronosapp.userService.entities.VerificationToken;
import org.capstone.chronosapp.userService.repository.VerificationTokenRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalTime;
import java.util.UUID;

@Service
public class VerificationTokenService {

    private final VerificationTokenRepository verificationTokenRepository;
    public VerificationTokenService(VerificationTokenRepository verificationTokenRepository) {
        this.verificationTokenRepository = verificationTokenRepository;
    }

    public VerificationToken createVerificationToken(Long userId) {
        String token = UUID.randomUUID().toString();
        VerificationToken verificationToken = new VerificationToken(token, userId,
                LocalTime.now().plusHours(12));
        return verificationTokenRepository.save(verificationToken);
    }

    public VerificationToken getVerificationTokenByUserId(Long userId) {
        return verificationTokenRepository.findByUserId(userId);
    }
}
