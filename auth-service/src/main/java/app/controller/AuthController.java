package app.controller;

import app.dto.auth.RegisterRequestDto;
import app.dto.auth.AuthResponseDto;
import app.dto.auth.LoginRequestDto;
import app.service.AuthService;
import app.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/auth")
@RequiredArgsConstructor
public class AuthController {
    private final UserService userService;
    private final AuthService authService;

    @PostMapping("/register")
    public ResponseEntity<Void> register(@RequestBody RegisterRequestDto registerRequestDto) {
        userService.register(registerRequestDto);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .build();
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponseDto> login(@RequestBody LoginRequestDto loginRequestDto) {
        AuthResponseDto authResponse = authService.login(loginRequestDto);

        return ResponseEntity
                .ok(authResponse);
    }
}
