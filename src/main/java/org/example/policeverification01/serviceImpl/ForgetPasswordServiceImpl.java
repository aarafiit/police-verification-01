package org.example.policeverification01.serviceImpl;

import lombok.RequiredArgsConstructor;
import org.example.policeverification01.dto.ForgetRequest;
import org.example.policeverification01.entity.AuthorityEmail;
import org.example.policeverification01.entity.User;
import org.example.policeverification01.repo.AuthorityEmailRepository;
import org.example.policeverification01.repo.UserRepository;
import org.example.policeverification01.service.AuthService;
import org.example.policeverification01.service.EmailService;
import org.example.policeverification01.service.ForgetPasswordService;
import org.example.policeverification01.util.SecurityUtil;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class ForgetPasswordServiceImpl implements ForgetPasswordService {

    private final UserRepository userRepository;
    private final AuthorityEmailRepository emailRepository;
    private final UserDetailsServiceImpl userDetailsService;
    private final AuthService authService;
    private final SecurityUtil securityUtil;
    private final EmailService emailService;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void forgetPassword(String emailOrPin) {

        String email = emailOrPin.contains("edu.bd") ? emailOrPin : null;
        String pin = emailOrPin.contains("edu.bd") ? null : emailOrPin;
        Optional<AuthorityEmail> instituteEmailDetails;

        if(email != null) {
            instituteEmailDetails =  emailRepository.findByEmail(email);
            if(instituteEmailDetails.isEmpty()){
                throw new RuntimeException("Not a valid Email : " + email);
            }
        }
        else if(pin != null){
            instituteEmailDetails = emailRepository.findByUserPin(pin);
            if(instituteEmailDetails.isEmpty()){
                throw new RuntimeException("Not a valid Pin : " + pin);
            }
        }
        else {
            throw new RuntimeException("Not a valid Email or Pin : " + emailOrPin);
        }


        UserDetails userDetails = userDetailsService.userToUserDetails(instituteEmailDetails.get().getUser());
        Map<String,Object> claims = Map.of("roles","AUTH_RESET_PASSWORD");

        String token = securityUtil.generateToken(userDetails.getUsername(),claims, false);

        emailService.sendEmail(instituteEmailDetails.get().getEmail(), token);
    }

    @Override
    public void resetPassword(String token, String newPassword) {

        securityUtil.extractClaim(token , claims -> {
            if(!claims.get("roles").equals("AUTH_RESET_PASSWORD")){
                throw new RuntimeException("Invalid token");
            }
            return true;
        });

        if(securityUtil.extractExpiration(token).before(new java.util.Date())){
            throw new RuntimeException("Token expired");
        }

        Optional<User> user = userRepository.findByPin(securityUtil.extractUsername(token));
        if(user.isEmpty()){
            throw new RuntimeException("User not found with pin: " + securityUtil.extractUsername(token));
        }
        user.get().setPassword(passwordEncoder.encode(newPassword));
        userRepository.save(user.get());
    }
}
