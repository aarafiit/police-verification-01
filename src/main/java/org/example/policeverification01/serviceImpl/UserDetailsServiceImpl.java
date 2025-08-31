package org.example.policeverification01.serviceImpl;

import lombok.RequiredArgsConstructor;
import org.example.policeverification01.entity.User;
import org.example.policeverification01.repo.UserRepository;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class UserDetailsServiceImpl  implements UserDetailsService {

    private final UserRepository userRepository;

    @Override
    public UserDetails loadUserByUsername(String pin) throws UsernameNotFoundException {
        User user = userRepository.findByPin(pin)
                .orElseThrow(() -> new UsernameNotFoundException("User not found"));

        return userToUserDetails(user);
    }

    public org.springframework.security.core.userdetails.User userToUserDetails(User user){
        return new org.springframework.security.core.userdetails.User(
                user.getPin(), user.getPassword(),
                user.getRoles().stream()
                        .map(r -> new SimpleGrantedAuthority("ROLE_" + r.getName()))
                        .collect(Collectors.toList())
        );
    }
}
