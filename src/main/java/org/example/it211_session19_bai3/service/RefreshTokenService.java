package org.example.it211_session19_bai3.service;

import org.example.it211_session19_bai3.entity.RefreshToken;
import org.example.it211_session19_bai3.repository.RefreshTokenRepository;
import org.example.it211_session19_bai3.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.UUID;

@Service
public class RefreshTokenService {

    @Autowired
    private RefreshTokenRepository refreshTokenRepository;
    @Autowired
    private UserRepository userRepository;

    @Transactional
    public RefreshToken createRefreshToken(Long userId, String deviceId) {
        RefreshToken refreshToken = new RefreshToken();
        refreshToken.setUser(userRepository.findById(userId).orElseThrow());
        refreshToken.setExpiryDate(Instant.now().plusMillis(86400000L)); // Hạn 1 ngày
        refreshToken.setToken(UUID.randomUUID().toString());
        refreshToken.setDeviceId(deviceId);

        refreshTokenRepository.deleteByUserIdAndDeviceId(userId, deviceId);

        return refreshTokenRepository.save(refreshToken);
    }

    @Transactional
    public void logoutDevice(Long userId, String deviceId) {
        refreshTokenRepository.deleteByUserIdAndDeviceId(userId, deviceId);
    }

    @Transactional
    public void logoutAllDevices(Long userId) {
        refreshTokenRepository.deleteAllByUserId(userId);
    }
}
