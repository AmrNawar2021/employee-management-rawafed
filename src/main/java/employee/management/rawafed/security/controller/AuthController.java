package employee.management.rawafed.security.controller;

import employee.management.rawafed.security.dto.AuthRequest;
import employee.management.rawafed.security.dto.AuthResponse;
import employee.management.rawafed.security.dto.RegisterRequest;
import employee.management.rawafed.security.service.AuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/register")
    public AuthResponse register(
            @Valid @RequestBody RegisterRequest request
    ) {

        return authService.register(request);
    }

    @PostMapping("/login")
    public AuthResponse login(
            @Valid @RequestBody AuthRequest request
    ) {

        return authService.authenticate(request);
    }
}