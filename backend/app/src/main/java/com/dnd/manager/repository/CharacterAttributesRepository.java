package com.dnd.manager.repository;

import com.dnd.manager.model.CharacterAttributes;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CharacterAttributesRepository extends JpaRepository<CharacterAttributes,Long> {
    CharacterAttributes findByCharacterId(Long aLong);

    List<CharacterAttributes> findAllByCharacterId(Long aLong);
}
