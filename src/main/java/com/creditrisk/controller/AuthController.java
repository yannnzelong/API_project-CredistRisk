package com.creditrisk.controller;

import com.creditrisk.security.JwtUtil;
import com.creditrisk.model.User;
import com.creditrisk.repository.UserRepository;
import com.creditrisk.dto.AuthResponse;
import com.creditrisk.dto.LoginRequest;
import com.creditrisk.dto.RegisterRequest;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;

    public AuthController(UserRepository userRepository,
                          PasswordEncoder passwordEncoder,
                          JwtUtil jwtUtil) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtUtil = jwtUtil;
    }

    @PostMapping("/register")
    public ResponseEntity<AuthResponse> register(@RequestBody RegisterRequest request) {

    	User user = new User();
        user.setUsername(request.getUsername());
        user.setEmail(request.getEmail()); // On met bien l'email
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setRole("USER"); // On force le rôle USER par défaut

        userRepository.save(user);
     // 2. GÉNÉRATION DU TOKEN IMMÉDIATE
        String token = jwtUtil.generateToken(user.getUsername());

        // 3. On renvoie le token dans un objet JSON
        return ResponseEntity.ok(new AuthResponse(token));
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@RequestBody LoginRequest request) {

    	User user = userRepository.findByUsername(request.getUsername()).orElse(null);

        if (user == null || !passwordEncoder.matches(request.getPassword(), user.getPassword())) {
        	return ResponseEntity.status(401).build();
        }

        String token = jwtUtil.generateToken(user.getUsername());
        
        return ResponseEntity.ok(new AuthResponse(token));
    }

    @GetMapping("/me")
    public String me(@RequestHeader("Authorization") String token) {

        String jwt = token.replace("Bearer ", "");
        String username = jwtUtil.extractUsername(jwt);

        return "Authenticated as: " + username;
    }
}
