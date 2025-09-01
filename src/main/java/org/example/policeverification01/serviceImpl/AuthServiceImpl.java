package org.example.policeverification01.serviceImpl;

import lombok.RequiredArgsConstructor;
import org.example.policeverification01.dto.AuthRequest;
import org.example.policeverification01.dto.RegisterRequest;
import org.example.policeverification01.entity.Role;
import org.example.policeverification01.entity.User;
import org.example.policeverification01.repo.RoleRepository;
import org.example.policeverification01.repo.UserRepository;
import org.example.policeverification01.service.AuthService;
import org.example.policeverification01.util.SecurityUtil;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final RoleRepository roleRepository;
    private final AuthenticationManager authenticationManager;
    private final UserDetailsServiceImpl userDetailsService;
    private final SecurityUtil securityUtil;

    @Override
    public void registerUser(RegisterRequest request) {
        try {
            userRepository.findByPin(request.getPin()).ifPresent(user -> {
                throw new RuntimeException("User already exists");
            });

            User user = new User();
            user.setPin(request.getPin());
            user.setPassword(passwordEncoder.encode(request.getPassword()));
            Set<Role> roles = roleRepository.findAllByIds(request.getRoleIds());
            user.setRoles(roles);
            userRepository.save(user);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public String authenticateAndCreateJwt(AuthRequest request) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.getPin(), request.getPassword())
        );
        UserDetails user = userDetailsService.loadUserByUsername(request.getPin());
        Map<String,Object> claims = Map.of("roles",user.getAuthorities());
        return securityUtil.generateToken(user.getUsername(),claims,false);
    }
}
