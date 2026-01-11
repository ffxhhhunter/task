package app.service;

import app.dto.auth.AuthResponseDto;
import app.dto.auth.LoginRequestDto;
import app.entity.user.User;
import app.jwt.JwtCore;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
@RequiredArgsConstructor
public class AuthService {
    private final UserService userService;
    private final AuthenticationManager authenticationManager;
    private final JwtCore jwtCore;

    public AuthResponseDto login(LoginRequestDto loginRequestDto) {
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(loginRequestDto.getUsername(), loginRequestDto.getPassword())
        );

        String jwtToken = jwtCore.generateJwt((UserDetails) authentication.getPrincipal());

        return new AuthResponseDto(jwtToken);
    }

    public User getAuthorizedUser(String authHeader) {
        String token = authHeader.substring(7);
        String username = jwtCore.extractUsername(token);
        return userService.getByUsername(username);
    }
}
