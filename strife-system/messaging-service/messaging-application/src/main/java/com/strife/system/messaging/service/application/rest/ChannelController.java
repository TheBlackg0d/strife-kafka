package com.strife.system.messaging.service.application.rest;

import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.strife.system.messaging.service.application.service.dto.command.channel.CreateDmCommand;
import com.strife.system.messaging.service.application.service.dto.command.channel.CreateGroupDmCommand;
import com.strife.system.messaging.service.application.service.dto.response.channel.ChannelDetailsResponse;
import com.strife.system.messaging.service.application.service.dto.response.channel.ChannelResponse;
import com.strife.system.messaging.service.application.service.port.input.service.ChannelApplicationService;
import com.strife.system.security.jwt.JwtPrincipal;

import java.util.List;
import java.util.UUID;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@RestController
@RequestMapping("/api/channels")
public class ChannelController {

    private final ChannelApplicationService channelApplicationService;

    public ChannelController(ChannelApplicationService channelApplicationService) {
        this.channelApplicationService = channelApplicationService;
    }

    @GetMapping("")
    public ResponseEntity<List<ChannelResponse>> getPrivateChannels(
            @AuthenticationPrincipal JwtPrincipal jwtPrincipal) {
        List<ChannelResponse> channels = channelApplicationService.getPrivateChannels(jwtPrincipal);
        return ResponseEntity.ok(channels);
    }

    @GetMapping("/friend/{friendId}")
    public ResponseEntity<ChannelResponse> getDmChannel(
            @AuthenticationPrincipal JwtPrincipal jwtPrincipal,
            @PathVariable UUID friendId) {
        ChannelResponse channel = channelApplicationService.getDmChannel(jwtPrincipal, friendId);
        return ResponseEntity.ok(channel);
    }

    @GetMapping("/{channelId}")
    public ResponseEntity<ChannelDetailsResponse> getChannelDetails(
            @PathVariable UUID channelId,
            @AuthenticationPrincipal JwtPrincipal jwtPrincipal) {

        ChannelDetailsResponse channelDetails = channelApplicationService.getChannelDetails(channelId, jwtPrincipal);
        return ResponseEntity.ok(channelDetails);
    }

    @PostMapping("/dm")
    public ResponseEntity<ChannelResponse> createDm(@RequestBody CreateDmCommand command) {
        ChannelResponse channel = channelApplicationService.createDm(command);
        return ResponseEntity.ok(channel);
    }

    @PostMapping("/group")
    public ResponseEntity<ChannelResponse> createGroupDm(@RequestBody CreateGroupDmCommand command) {
        ChannelResponse channel = channelApplicationService.createGroupDm(command);
        return ResponseEntity.ok(channel);
    }

}
