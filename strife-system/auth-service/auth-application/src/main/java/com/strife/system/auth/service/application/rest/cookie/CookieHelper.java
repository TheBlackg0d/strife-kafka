package com.strife.system.auth.service.application.rest.cookie;

import java.util.UUID;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseCookie;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.web.util.WebUtils;

import com.strife.system.auth.service.application.config.RefreshTokenCookieConfigData;

import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;

@Component
public class CookieHelper {

    private final RefreshTokenCookieConfigData cookieConfigData;

    public CookieHelper(RefreshTokenCookieConfigData cookieConfigData) {
        this.cookieConfigData = cookieConfigData;
    }

    public ResponseCookie saveRefreshTokenCookie(UUID refreshToken) {
        return ResponseCookie.from(cookieConfigData.name(), refreshToken.toString())
                .httpOnly(cookieConfigData.httpOnly())
                .secure(cookieConfigData.secure())
                .sameSite(cookieConfigData.sameSite())
                .maxAge(cookieConfigData.expiration())
                .build();
    }

    public ResponseCookie deleteRefreshTokenCookie() {
        return ResponseCookie.from(cookieConfigData.name(), "")
                .httpOnly(cookieConfigData.httpOnly())
                .secure(cookieConfigData.secure())
                .sameSite(cookieConfigData.sameSite())
                .maxAge(0)
                .build();
    }

    public UUID getRefreshTokenFromCookie(HttpServletRequest request) {
        Cookie token = WebUtils.getCookie(request, cookieConfigData.name());

        if (token == null) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Refresh token not found");
        }

        return UUID.fromString(token.getValue());

    }
}
