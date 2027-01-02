package com.dnd.manager.service;

import com.dnd.manager.dto.CharacterInfoResponse;
import com.dnd.manager.mapper.CharacterMapper;
import com.dnd.manager.model.Character;
import com.dnd.manager.model.CharacterAttributes;
import com.dnd.manager.repository.CharacterAttributesRepository;
import com.dnd.manager.repository.CharacterRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CharacterService {

    private final CharacterRepository repository;
    private final CharacterAttributesRepository attributesRepository;
    private final CharacterMapper mapper;

    public List<CharacterInfoResponse> getCharacter(String username) {
        List<Character> character = repository.findAllByEmail(username);
        List<CharacterInfoResponse> list = new ArrayList<>();
        for (Character c : character) {
            CharacterAttributes attributes = (attributesRepository.findByCharacterId(c.getId()));
            list.add(mapper.toResponse(c,attributes));
        }
        return list;
    }
}
