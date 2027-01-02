package com.dnd.manager.dto;


import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CharacterInfoResponse {
    private Long id;
    private Long userId;

    private String name;
    private String race;
    private String characterClass;

    private Integer level;
    private Integer experience;
    private Integer health;
    private Integer armor;

    private Integer strength;
    private Integer dexterity;
    private Integer constitution;
    private Integer intelligence;
    private Integer wisdom;
    private Integer charisma;
}
