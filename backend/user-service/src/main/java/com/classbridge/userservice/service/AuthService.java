package com.classbridge.userservice.service;

import com.classbridge.userservice.dto.RegisterRequest;
import com.classbridge.userservice.dto.UserResponse;
import com.classbridge.userservice.entity.TutorProfile;
import com.classbridge.userservice.entity.User;
import com.classbridge.userservice.enums.Role;
import com.classbridge.userservice.exception.EmailAlreadyUsedException;
import com.classbridge.userservice.repository.TutorProfileRepository;
import com.classbridge.userservice.repository.UserRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Locale;



@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final TutorProfileRepository tutorProfileRepository;
    private final PasswordEncoder passwordEncoder;

    @Transactional
    public UserResponse register(RegisterRequest request){
        String normalizedEmail = request.email().trim().toLowerCase(Locale.ROOT);
        if(userRepository.existsByEmail(normalizedEmail)){
            throw new EmailAlreadyUsedException(normalizedEmail);
        }

        String hashedPassword = passwordEncoder.encode(request.password());
        User user = new User(
                normalizedEmail,
                hashedPassword,
                request.fullName().trim(),
                request.role()
        );

        try {
                user = userRepository.saveAndFlush(user);
        }catch (DataIntegrityViolationException ex){
            throw new EmailAlreadyUsedException(normalizedEmail);
        }

        if(user.getRole() == Role.TUTOR){
            TutorProfile profile = new TutorProfile(user, null, List.of());
            tutorProfileRepository.save(profile);
        }

        return UserResponse.from(user);
    }
}
