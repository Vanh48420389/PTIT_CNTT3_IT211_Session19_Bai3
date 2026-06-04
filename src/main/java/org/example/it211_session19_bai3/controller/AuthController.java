package org.example.it211_session19_bai3.controller;

import org.example.it211_session19_bai3.service.RefreshTokenService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired
    private RefreshTokenService refreshTokenService;

    @PostMapping("/logout")
    public ResponseEntity<?> logout(
            @RequestHeader("X-Device-ID") String deviceId,
            @RequestAttribute("userId") Long userId) {

        refreshTokenService.logoutDevice(userId, deviceId);
        return ResponseEntity.ok("Đã đăng xuất thành công khỏi thiết bị hiện tại.");
    }

    @PostMapping("/logoutAllDevices")
    public ResponseEntity<?> logoutAllDevices(@RequestAttribute("userId") Long userId) {

        refreshTokenService.logoutAllDevices(userId);
        return ResponseEntity.ok("Đã vô hiệu hóa toàn bộ các phiên đăng nhập trên tất cả thiết bị.");
    }
}
