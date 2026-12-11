package ru.sental.mainmodulespringsecurity.model.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


@Setter
@Getter
@Entity
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "ability_scores")
public class AbilityScores {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ability_scores_id")
    private long abilityScoresId;

    @Column(name = "ability_score_points",nullable = false)
    private int abilityScorePoints;

    @Column(name = "strength_value",nullable = false)
    private int strengthValue;
    @Column(name = "strength_modifier",nullable = false)
    private int strengthModifier;

    @Column(name = "dexterity_value",nullable = false)
    private int dexterityValue;
    @Column(name = "dexterity_modifier",nullable = false)
    private int dexterityModifier;

    @Column(name = "constitution_value",nullable = false)
    private int constitutionValue;
    @Column(name = "constitution_modifier",nullable = false)
    private int constitutionModifier;

    @Column(name = "intelligence_value",nullable = false)
    private int intelligenceValue;
    @Column(name = "intelligence_modifier",nullable = false)
    private int intelligenceModifier;

    @Column(name = "wisdom_value",nullable = false)
    private int wisdomValue;
    @Column(name = "wisdom_modifier",nullable = false)
    private int wisdomModifier;

    @Column(name = "charisma_value",nullable = false)
    private int charismaValue;
    @Column(name = "charisma_modifier",nullable = false)
    private int charismaModifier;

}
