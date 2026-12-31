package com.example.securedata.service;

import com.example.securedata.entity.AppUser;
import com.example.securedata.repository.AppUserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class RegistrationService {
    private final AppUserRepository users;
    private final PasswordEncoder encoder;

    public RegistrationService(AppUserRepository users, PasswordEncoder encoder) {
        this.users = users;
        this.encoder = encoder;
    }


    @Transactional
    public void register(String fullName, String email, String rawPassword) {

        System.out.println("REGISTER SERVICE STARTED");

        String normalizedEmail = email.trim().toLowerCase();

        if (users.existsByEmailIgnoreCase(normalizedEmail)) {
            throw new IllegalArgumentException(
                    "An account with this email already exists."
            );
        }

        AppUser user = new AppUser(
                fullName.trim(),
                normalizedEmail,
                encoder.encode(rawPassword)
        );

        System.out.println("SAVING USER TO DATABASE");

        AppUser savedUser = users.saveAndFlush(user);

        System.out.println("USER SAVED ID: " + savedUser.getId());
        System.out.println("USER SAVED EMAIL: " + savedUser.getEmail());
        System.out.println("TOTAL USERS: " + users.count());
    }
}