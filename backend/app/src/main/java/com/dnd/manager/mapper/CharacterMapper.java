package com.dnd.manager.mapper;

import com.dnd.manager.dto.CharacterInfoResponse;
import com.dnd.manager.model.Character;
import com.dnd.manager.model.CharacterAttributes;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

import java.util.List;

@Mapper
public interface CharacterMapper {

    CharacterInfoResponse toResponse(Character character, CharacterAttributes attributes);
}
