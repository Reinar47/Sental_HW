package ru.sental.mainmodulespringsecurity.model.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;
import ru.sental.mainmodulespringsecurity.model.constant.WeaponBonus;
import ru.sental.mainmodulespringsecurity.model.constant.WeaponDmg;
import ru.sental.mainmodulespringsecurity.model.constant.WeaponType;

import java.util.ArrayList;
import java.util.List;

@Setter
@Getter
@Builder
@Entity
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "weapon")
public class Weapon {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "weapon_id")
    private long weaponId;

    @Column(name = "weapon_name",nullable = false,length = 30)
    private String weaponName;

    @Enumerated(EnumType.STRING)
    @Column(name = "weapon_dmg", nullable = false)
    private WeaponDmg weaponDamage;

    @Enumerated(EnumType.STRING)
    @Column(name = "weapon_bonus", nullable = false)
    private WeaponBonus weaponBonus;

    @Enumerated(EnumType.STRING)
    @Column(name = "weapon_type",nullable = false)
    private WeaponType weaponType;

    @Column(name = "weapon_description", nullable = false)
    private String weaponDescription;

    @Column(name = "weapon_equipped",nullable=false)
    private Boolean weaponEquipped;

    @Column(name = "range",nullable = false)
    private int weaponRangeFt;

    @Column(name = "weapon_weight",nullable = false)
    private int weaponWeightLbs;

    @Builder.Default
    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    @ManyToMany(mappedBy = "weapons")
    List<GameCharacter> gameCharacters = new ArrayList<>();
}
