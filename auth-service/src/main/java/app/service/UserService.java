package app.service;

import app.dto.auth.RegisterRequestDto;
import app.entity.user.User;
import app.entity.user.UserRole;
import app.exception.UserAlreadyExistsException;
import app.exception.UserNotFoundException;
import app.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
@RequiredArgsConstructor
public class UserService {
    private final PasswordEncoder passwordEncoder;
    private final UserRepository userRepository;

    public void register(RegisterRequestDto authRequest) {
        String encodedPassword = passwordEncoder.encode(authRequest.getPassword());

        User user = new User();
        user.setUsername(authRequest.getUsername());
        user.setEmail(authRequest.getEmail());
        user.setHashedPassword(encodedPassword);
        user.addUserRole(UserRole.REGULAR);

        try {
            userRepository.saveAndFlush(user);
        } catch (DataIntegrityViolationException e) {
            throw new UserAlreadyExistsException("User with such a data already exists.");
        }
    }

    public User getByUsername(String username) {
        return userRepository.findByUsername(username)
                .orElseThrow(() -> new UserNotFoundException("User with username %s not found."
                        .formatted(username)));
    }

    public User getByEmail(String email) {
        return userRepository.findByEmail(email)
                .orElseThrow(() -> new UserNotFoundException("User with email %s not found."
                        .formatted(email)));
    }
}
