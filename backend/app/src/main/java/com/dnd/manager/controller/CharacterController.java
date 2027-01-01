package com.dnd.manager.controller;


import com.dnd.manager.dto.CharacterInfoResponse;
import com.dnd.manager.security.CustomUserDetails;
import com.dnd.manager.service.CharacterService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/character")
@PreAuthorize("hasAnyRole('PLAYER')")
public class CharacterController {

    public final CharacterService service;

    @GetMapping("/{id}")
    public List<CharacterInfoResponse> getCharacter(@AuthenticationPrincipal CustomUserDetails userDetails) {
        return service.getCharacter(userDetails.getUsername());
    }
}
