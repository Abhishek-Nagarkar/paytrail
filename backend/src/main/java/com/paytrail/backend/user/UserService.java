package com.paytrail.backend.user;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Locale;
import java.util.Optional;

@Service
public class UserService {
    // inject repository instance

    private final UserRepository repository;
    private final PasswordEncoder encoder = new BCryptPasswordEncoder();
    private final JwtService jwtService;

    public UserService(UserRepository repository, JwtService jwtService) {
        this.repository = repository;
        this.jwtService = jwtService;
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

    public LoginResponse login(LoginRequest request){
        // check if email present
        String email = request.email().trim().toLowerCase(Locale.ROOT);
        User user = repository.findByEmail(email).orElseThrow(InvalidCredentialsException::new);

        // check password
        if(!encoder.matches(request.password(), user.getPasswordHash())){
            throw new InvalidCredentialsException();
        }
        String token = jwtService.createToken(user.getId());
        return new LoginResponse(token);
    }

    public UserResponse getById(Long id){
        User user = repository.findById(id).orElseThrow(InvalidCredentialsException::new);
        return UserResponse.from(user);
    }
}
