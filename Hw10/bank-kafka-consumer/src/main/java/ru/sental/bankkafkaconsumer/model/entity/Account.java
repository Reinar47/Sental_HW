package ru.sental.bankkafkaconsumer.model.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@Setter
@Getter
@Entity
@NoArgsConstructor
@Table(name = "account")
public class Account {

    @Id
    @Column(name = "id")
    private Long Id;

    @Column(name = "balance")
    private BigDecimal balance;
}


