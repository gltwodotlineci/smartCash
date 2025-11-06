package com.example.smartcashout.auth;

import com.example.smartcashout.user.model.User;
import com.example.smartcashout.user.model.User.UserRole;
import com.example.smartcashout.user.repository.UserRepo;
import com.example.smartcashout.user.service.JwtService;

import java.util.HashMap;

import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthenticationController {

    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;
    private final UserRepo userRepo;
    private final PasswordEncoder passwordEncoder;

    public AuthenticationController(AuthenticationManager authenticationManager,
                                    JwtService jwtService,
                                    UserRepo userRepo,
                                    PasswordEncoder passwordEncoder) {
        this.authenticationManager = authenticationManager;
        this.jwtService = jwtService;
        this.userRepo = userRepo;
        this.passwordEncoder = passwordEncoder;
    }

    // LOGIN endpoint
    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@RequestBody AuthRequest request) {
        // Authenticate credentials
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.getEmail(), request.getPassword())
        );
        // Retrieve user details from authentication principal
        User user = (User) authentication.getPrincipal();
        // Generate JWT token
        String token = jwtService.generateToken(user);

        // Return token to client
        return ResponseEntity.ok(new AuthResponse(token));
    }

    @PostMapping("/signup")
    public ResponseEntity<HashMap<String, String>> register(@RequestBody RegisterRequest request) {
        if (userRepo.findByEmail(request.getEmail()).isPresent() ||
            userRepo.existsByUsername(request.getUsername())) {
            HashMap<String, String> error = new HashMap<>();
            error.put("error", "Email or username already in use");
            return ResponseEntity.badRequest().body(error);
        }

        User newUser = new User(
                request.getUsername(),
                request.getEmail(),
                passwordEncoder.encode(request.getPassword()),
                UserRole.MEMBER
        );
        System.out.println("Registering user: " + newUser.getEmail());

        userRepo.save(newUser);
        String token = jwtService.generateToken(newUser);
        HashMap<String, String> response = new HashMap<>();
        response.put("token", token);
        response.put("message", "User registered successfully");
        return ResponseEntity.ok(response);
    }

}

