package com.dnd.manager.model;

import com.dnd.manager.model.Enum.Class;
import com.dnd.manager.model.Enum.Race;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@RequiredArgsConstructor
@Table(name = "character")
public class Character {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull
    @Column(name = "user_id")
    private Long userId;

    @NotBlank
    @Size(max = 150)
    @Column(name = "name")
    private String name;

    @NotBlank
    @Size(max = 50)
    @Column(name = "race")
    @Enumerated(EnumType.STRING)
    private Race race;

    @NotBlank
    @Size(max = 150)
    @Column(name = "class")
    @Enumerated(EnumType.STRING)
    private Class aClass;

    @Column(name = "level")
    private Integer level = 1;

    @Column(name = "experience")
    private Integer experience = 0;
}
