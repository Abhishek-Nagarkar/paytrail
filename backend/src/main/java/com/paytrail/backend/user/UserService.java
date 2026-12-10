package com.paytrail.backend.user;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Locale;

@Service
public class UserService {
    // inject repository instance

    private final UserRepository repository;
    private final PasswordEncoder encoder = new BCryptPasswordEncoder();

    public UserService(UserRepository repository) {
        this.repository = repository;
    }

    public UserResponse signup(SignupRequest request) {
        // check email already present
        String email = request.email().trim().toLowerCase(Locale.ROOT);
        if(repository.findByEmail(email).isPresent()){
            throw new EmailAlreadyUsedException(email);
        }
        // hash the password
        String hash = encoder.encode(request.password());
        // save user and return userresponse
        User user = new User(request.name(), email, hash);
        User saved = repository.save(user);
        return UserResponse.from(saved);
    }
}
