package lk.icet.smart_task_manager.controller;

import lk.icet.smart_task_manager.dto.AuthRequest;
import lk.icet.smart_task_manager.dto.AuthResponse;
import lk.icet.smart_task_manager.dto.RegisterRequest;
import lk.icet.smart_task_manager.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/auth") // මේ URL එකට තමයි React එකෙන් කතා කරන්නේ
@RequiredArgsConstructor
@CrossOrigin("*") // React එකෙන් එන Request වලට අවසර දෙනවා
public class AuthController {

    private final AuthService authService;

    // /api/v1/auth/register
    @PostMapping("/register")
    public ResponseEntity<AuthResponse> register(
            @RequestBody RegisterRequest request
    ) {
        return ResponseEntity.ok(authService.register(request));
    }

    // /api/v1/auth/authenticate
    @PostMapping("/authenticate")
    public ResponseEntity<AuthResponse> authenticate(
            @RequestBody AuthRequest request
    ) {
        return ResponseEntity.ok(authService.authenticate(request));
    }
}