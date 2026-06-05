package com.mo.financemanager.entity;

import com.mo.financemanager.enums.AccountType;
import jakarta.persistence.*;

import java.math.BigDecimal;
import java.util.List;

@Entity
public class Account {
    public Account() {

    }

    @Id
    @GeneratedValue
    private Long id;
    private String name;
    private BigDecimal balance;
    @Enumerated(EnumType.STRING)
    private AccountType type;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public BigDecimal getBalance() {
        return balance;
    }

    public void setBalance(BigDecimal balance) {
        this.balance = balance;
    }

    public AccountType getType() {
        return type;
    }

    public void setType(AccountType type) {
        this.type = type;
    }
    @OneToMany(mappedBy = "account")
    private List<Transaction> transactions;
}
