package com.dnd.manager.controller;

import com.dnd.manager.dto.PasswordChangeRequest;
import com.dnd.manager.dto.ProfileRequest;
import com.dnd.manager.dto.ProfileResponse;
import com.dnd.manager.security.CustomUserDetails;
import com.dnd.manager.service.ProfileService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/profile")
@RequiredArgsConstructor
@PreAuthorize("hasAnyRole('PLAYER')")
public class ProfileController {

    private final ProfileService profileService;


    @GetMapping
    public ProfileResponse view(@AuthenticationPrincipal CustomUserDetails userDetails) {
        String email = userDetails.getUsername();
        return profileService.view(email);
    }

    @PatchMapping
    public ProfileResponse edit(@AuthenticationPrincipal CustomUserDetails userDetails, @Valid @RequestBody ProfileRequest request) {
        String email = userDetails.getUsername();
        return profileService.edit(email, request);
    }

    @RequestMapping("/password")
    @PostMapping
    public ProfileResponse changePassword(@AuthenticationPrincipal CustomUserDetails userDetails, @Valid @RequestBody PasswordChangeRequest request) {
        String email = userDetails.getUsername();
        return profileService.changePassword(email, request);
    }

}
