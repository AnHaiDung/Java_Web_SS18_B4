package com.demo.ss18_b4.service;

import com.demo.ss18_b4.dto.response.UserResponse;
import com.demo.ss18_b4.entity.User;
import com.demo.ss18_b4.enums.Role;
import com.demo.ss18_b4.repository.UserRepository;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import static org.springframework.http.HttpStatus.BAD_REQUEST;
import static org.springframework.http.HttpStatus.NOT_FOUND;
import static org.springframework.http.HttpStatus.UNAUTHORIZED;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public UserResponse updateRole(Long id, Role role, Authentication authentication) {
        User currentUser = getUserFromAuthentication(authentication);
        User user = userRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(NOT_FOUND, "Khong tim thay user"));

        if (currentUser.getId().equals(user.getId())) {
            throw new ResponseStatusException(BAD_REQUEST, "Admin khong tu doi role cua chinh minh");
        }

        user.setRole(role);
        User savedUser = userRepository.save(user);
        return UserResponse.fromUser(savedUser);
    }

    public UserResponse getCurrentUser(Authentication authentication) {
        User user = getUserFromAuthentication(authentication);
        return UserResponse.fromUser(user);
    }

    private User getUserFromAuthentication(Authentication authentication) {
        if (authentication == null || !authentication.isAuthenticated()) {
            throw new ResponseStatusException(UNAUTHORIZED, "Ban chua dang nhap");
        }

        return userRepository.findByUsername(authentication.getName())
                .orElseThrow(() -> new ResponseStatusException(UNAUTHORIZED, "Tai khoan khong hop le"));
    }
}
