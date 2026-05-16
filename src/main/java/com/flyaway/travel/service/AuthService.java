package com.flyaway.travel.service;

import com.flyaway.travel.dto.LoginDto;
import com.flyaway.travel.dto.TokenDto;
import com.flyaway.travel.dto.UserRegisterDto;
import com.flyaway.travel.dto.UserResponseDto;
import com.flyaway.travel.model.User;
import com.flyaway.travel.repository.UserRepository;
import com.flyaway.travel.security.JwtService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    private final AuthenticationManager authenticationManager;
    private final ModelMapper modelMapper;

    public UserResponseDto register(UserRegisterDto request) {
        User user = User.builder()
                .firstName(request.getFirstName())
                .lastName(request.getLastName())
                .email(request.getEmail())
                .password(passwordEncoder.encode(request.getPassword()))
                .build();
        User savedUser = userRepository.save(user);
        return new UserResponseDto(savedUser.getId());
    }

    public TokenDto login(LoginDto request) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getEmail(),
                        request.getPassword()
                )
        );
        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow();
        var userDetails = new org.springframework.security.core.userdetails.User(
                user.getEmail(), user.getPassword(), java.util.Collections.emptyList());
        String jwtToken = jwtService.generateToken(userDetails);
        return new TokenDto(jwtToken);
    }
}
