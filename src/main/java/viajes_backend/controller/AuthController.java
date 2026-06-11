package viajes_backend.controller;

import org.springframework.web.bind.annotation.*;
import viajes_backend.dto.AuthResponse;
import viajes_backend.dto.LoginRequest;
import viajes_backend.dto.RegisterRequest;
import viajes_backend.security.JwtService;
import viajes_backend.service.AuthService;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin("*")
public class AuthController {

    private final AuthService authService;
    private final JwtService jwtService;

    public AuthController(AuthService service, JwtService jwtService) {
        this.authService = service;
        this.jwtService = jwtService;
    }

    @PostMapping("/register")
    public AuthResponse register(@RequestBody RegisterRequest request){
        return authService.register(request);
    }

    @PostMapping("/login")
    public AuthResponse login(@RequestBody LoginRequest request) {

        AuthResponse response = authService.login(request);

        // 🔐 Generar JWT REAL
        String token = jwtService.generateToken(
                response.getId(),
                response.getRole()
        );

        response.setToken(token);

        return response;
    }



}
