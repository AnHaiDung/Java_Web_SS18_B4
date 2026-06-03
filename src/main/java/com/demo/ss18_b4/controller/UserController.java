package com.demo.ss18_b4.controller;

import com.demo.ss18_b4.dto.request.UpdateRoleRequest;
import com.demo.ss18_b4.dto.response.UserResponse;
import com.demo.ss18_b4.service.UserService;
import jakarta.validation.Valid;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PutMapping("/{id}/role")
    public UserResponse updateRole(@PathVariable Long id,
                                   @Valid @RequestBody UpdateRoleRequest request,
                                   Authentication authentication) {
        return userService.updateRole(id, request.getRole(), authentication);
    }

    @GetMapping("/me")
    public UserResponse getCurrentUser(Authentication authentication) {
        return userService.getCurrentUser(authentication);
    }
}
