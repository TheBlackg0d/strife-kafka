package com.strife.system.auth.service.application.rest;

import lombok.extern.slf4j.Slf4j;
import com.strife.system.auth.service.application.rest.cookie.CookieHelper;

import java.util.UUID;

import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseCookie;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.strife.system.auth.service.application.domain.service.dto.commands.LoggedUserCommand;
import com.strife.system.auth.service.application.domain.service.dto.commands.RegisterCommand;
import com.strife.system.auth.service.application.domain.service.dto.response.AuthResponse;
import com.strife.system.auth.service.application.domain.service.dto.response.AuthTokens;
import com.strife.system.auth.service.application.domain.service.ports.inputs.service.AuthApplicationService;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import org.springframework.web.bind.annotation.GetMapping;

@Slf4j
@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthApplicationService authApplicationService;

    private final CookieHelper cookieHelper;

    public AuthController(AuthApplicationService authApplicationService, CookieHelper cookieHelper) {
        this.authApplicationService = authApplicationService;
        this.cookieHelper = cookieHelper;
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@RequestBody LoggedUserCommand command, HttpServletResponse response) {
        AuthResponse authResponse = authApplicationService.login(command);
        ResponseCookie refreshTokenCookie = cookieHelper.saveRefreshTokenCookie(authResponse.refreshToken());

        response.addHeader(HttpHeaders.SET_COOKIE, refreshTokenCookie.toString());

        return ResponseEntity.ok(authResponse);
    }

    @PostMapping("/register")
    public ResponseEntity<AuthResponse> register(@RequestBody RegisterCommand command, HttpServletResponse response) {
        AuthResponse authResponse = authApplicationService.register(command);
        ResponseCookie refreshTokenCookie = cookieHelper.saveRefreshTokenCookie(authResponse.refreshToken());
        response.addHeader(HttpHeaders.SET_COOKIE, refreshTokenCookie.toString());
        return ResponseEntity.ok(authResponse);
    }

    @GetMapping("/refresh-token")
    public ResponseEntity<AuthTokens> refreshToken(HttpServletRequest request, HttpServletResponse response) {
        log.info("getting a new refresh token");

        UUID refreshToken = cookieHelper.getRefreshTokenFromCookie(request);
        AuthTokens tokens = authApplicationService.refresh(refreshToken);

        ResponseCookie refreshTokenCookie = cookieHelper.saveRefreshTokenCookie(tokens.refreshToken());
        response.addHeader(HttpHeaders.SET_COOKIE, refreshTokenCookie.toString());

        log.info("New tokens issued: {}", tokens);
        return ResponseEntity.ok(tokens);
    }

    @PostMapping("/logout")
    public ResponseEntity<Void> logout(HttpServletRequest request, HttpServletResponse response) {

        UUID refreshToken = cookieHelper.getRefreshTokenFromCookie(request);

        authApplicationService.logout(refreshToken);

        response.addHeader(HttpHeaders.SET_COOKIE, cookieHelper.deleteRefreshTokenCookie().toString());

        return ResponseEntity.noContent().build();
    }

}
