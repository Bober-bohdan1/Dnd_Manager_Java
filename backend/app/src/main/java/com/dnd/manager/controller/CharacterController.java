package com.dnd.manager.controller;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@AllArgsConstructor
@RequestMapping("api/character")
public class CharacterController {

    private final  CharacterService service;

    @GetMapping("/{id}")
    public String getCharacterById(@PathVariable Long id) {
        return service.getInfo(id);
    }
}
