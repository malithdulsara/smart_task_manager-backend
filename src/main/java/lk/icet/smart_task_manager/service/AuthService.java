package lk.icet.smart_task_manager.service;

import lk.icet.smart_task_manager.dto.AuthRequest;
import lk.icet.smart_task_manager.dto.AuthResponse;
import lk.icet.smart_task_manager.dto.RegisterRequest;

public interface AuthService {
    AuthResponse register(RegisterRequest request);

    AuthResponse authenticate(AuthRequest request);
}
