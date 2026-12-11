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
import ru.sental.mainmodulespringsecurity.model.constant.MonsterType;

import java.util.ArrayList;
import java.util.List;

@Setter
@Getter
@Builder
@Entity
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "game_monster")
public class Monster {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "monster_id")
    private long monsterId;

    @Column(name = "monster_name", nullable = false)
    private String monsterName;

    @Enumerated(EnumType.STRING)
    @Column(name = "monster_type")
    private MonsterType monsterType;

    @Column(name = "monster_description")
    private String monsterDescription;

    @Column(name = "monster_str", nullable = false)
    private int monsterStrength;

    @Column(name = "monster_dex", nullable = false)
    private int monsterDexterity;

    @Column(name = "monster_con", nullable = false)
    private int monsterConstitution;

    @Column(name = "monster_int", nullable = false)
    private int monsterIntelligence;

    @Column(name = "monster_wis", nullable = false)
    private int monsterWisdom;

    @Column(name = "monster_cha", nullable = false)
    private int monsterCharisma;

    @Column(name = "monster_deleted", nullable = false)
    private boolean monsterDeleted;

    @Builder.Default
    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    @ManyToMany(mappedBy = "monsters")
    private List<UserAccount> userAccounts = new ArrayList<>();

}
