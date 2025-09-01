package org.example.policeverification01.controller;

import lombok.RequiredArgsConstructor;
import org.example.policeverification01.dto.AuthRequest;
import org.example.policeverification01.dto.ForgetRequest;
import org.example.policeverification01.dto.RefreshTokenDto;
import org.example.policeverification01.dto.RegisterRequest;
import org.example.policeverification01.repo.UserRepository;
import org.example.policeverification01.service.AuthService;
import org.example.policeverification01.service.ForgetPasswordService;
import org.example.policeverification01.service.RefreshTokenService;
import org.example.policeverification01.serviceImpl.UserDetailsServiceImpl;
import org.example.policeverification01.util.SecurityUtil;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequiredArgsConstructor
public class AuthController {

    private final AuthenticationManager authenticationManager;
    private final UserDetailsServiceImpl userDetailsService;
    private final SecurityUtil securityUtil;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthService authService;
    private final RefreshTokenService refreshTokenService;
    private final ForgetPasswordService forgetPasswordService;

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody AuthRequest request) {
        String jwt =authService.authenticateAndCreateJwt(request);
        RefreshTokenDto refreshToken = refreshTokenService.createRefreshToken(request.getPin());
        return ResponseEntity.ok(Map.of(
                "jwt", jwt,
                "refreshToken", refreshToken.getToken()
        ));
    }


    @PostMapping("/register")
    public ResponseEntity<String> register(@RequestBody RegisterRequest request) {
        authService.registerUser(request);
        return ResponseEntity.ok("User registered successfully");
    }

    @PostMapping("/forget-password")
    public ResponseEntity<String> forgetPassword(@RequestParam String emailOrPin) {
        forgetPasswordService.forgetPassword(emailOrPin);
        return ResponseEntity.ok("Password reset link sent to your email.");
    }

    @PostMapping("/reset-password")
    public ResponseEntity<String> resetPassword(@RequestParam String token,
                                                @RequestParam String newPassword) {
        forgetPasswordService.resetPassword(token, newPassword);
        return ResponseEntity.ok("Password reset successful!");
    }
}
