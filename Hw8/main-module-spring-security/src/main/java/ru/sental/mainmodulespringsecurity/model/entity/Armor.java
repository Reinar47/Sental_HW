package ru.sental.mainmodulespringsecurity.model.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.NamedAttributeNode;
import jakarta.persistence.NamedEntityGraph;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;
import ru.sental.mainmodulespringsecurity.model.constant.ArmorClass;

import java.util.ArrayList;
import java.util.List;

@Setter
@Getter
@Entity
@Builder
@ToString
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "armor")
@NamedEntityGraph(name = "Armor.withCharacters", attributeNodes = @NamedAttributeNode("gameCharacter"))
public class Armor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "armor_id")
    private long armorId;

    @Column(name = "armor_name", nullable = false, length = 30)
    private String armorName;

    @Enumerated(EnumType.STRING)
    @Column(name = "armor_class", nullable = false)
    private ArmorClass armorClass;

    @Column(name = "armor_weight", nullable = false)
    private int armorWeightLbs;

    @Column(name = "armor_description", nullable = false)
    private String armorDescription;

    @Column(name = "armor_equipped",nullable = false)
    private Boolean armorEquipped;

    @Builder.Default
    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    @OneToMany(mappedBy = "armor", fetch = FetchType.LAZY)
    List<GameCharacter> gameCharacter = new ArrayList<>();

}

