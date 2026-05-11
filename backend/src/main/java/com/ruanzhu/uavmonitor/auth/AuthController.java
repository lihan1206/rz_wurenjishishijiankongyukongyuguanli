package com.ruanzhu.uavmonitor.auth;

import com.ruanzhu.uavmonitor.common.ApiResponse;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/login")
    public ApiResponse<LoginResponse> login(@Valid @org.springframework.web.bind.annotation.RequestBody LoginRequest request) {
        return ApiResponse.ok("\u767b\u5f55\u6210\u529f", authService.login(request));
    }

    @GetMapping("/me")
    public ApiResponse<String> me(@RequestHeader(value = "X-Auth-Token", required = false) String token) {
        String username = authService.resolveUsername(token);
        if (username == null) {
            return ApiResponse.fail("\u672a\u767b\u5f55");
        }
        return ApiResponse.ok("\u67e5\u8be2\u6210\u529f", username);
    }
}
