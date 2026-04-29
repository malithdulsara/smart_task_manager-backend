package lk.icet.smart_task_manager.service.impl;

import lk.icet.smart_task_manager.dto.AuthRequest;
import lk.icet.smart_task_manager.dto.AuthResponse;
import lk.icet.smart_task_manager.dto.RegisterRequest;
import lk.icet.smart_task_manager.entity.User;
import lk.icet.smart_task_manager.repository.UserRepository;
import lk.icet.smart_task_manager.security.JwtService;
import lk.icet.smart_task_manager.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final UserRepository repository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    private final AuthenticationManager authenticationManager;

    @Override
    public AuthResponse register(RegisterRequest request) {
        var user = new User();
        user.setFirstName(request.getFirstName());
        user.setLastName(request.getLastName());
        user.setEmail(request.getEmail());
        user.setPassword(passwordEncoder.encode(request.getPassword())); // Password එක Encrypt කරනවා

        repository.save(user);

        var jwtToken = jwtService.generateToken(user); // අලුත් Token එකක් හදනවා
        return AuthResponse.builder()
                .token(jwtToken)
                .build();
    }

    @Override
    public AuthResponse authenticate(AuthRequest request) {
        // Password එක හරිද කියලා Spring Security එකෙන් Check කරගන්නවා
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getEmail(),
                        request.getPassword()
                )
        );

        // Password හරි නම් විතරයි මේ පේළියට එන්නේ
        var user = repository.findByEmail(request.getEmail())
                .orElseThrow();

        var jwtToken = jwtService.generateToken(user);
        return AuthResponse.builder()
                .token(jwtToken)
                .build();
    }
}