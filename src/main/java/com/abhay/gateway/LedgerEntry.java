package com.abhay.gateway;

import jakarta.persistence.*;

@Entity
@Table(name="ledger_entries")
public class LedgerEntry {
    @Id
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    private Long id;

    public Long getId() {
        return id;
    }

    private Long accountId;
    private Long amount;
    private Long transferId;

    @Enumerated(EnumType.STRING)
    private Direction direction;
    public LedgerEntry(){

    }

    public LedgerEntry(Long accountId, Long amount, Long transferId, Direction direction) {
        this.accountId = accountId;
        this.amount = amount;
        this.transferId = transferId;
        this.direction = direction;
    }

    public Long getAccountId() {
        return accountId;
    }

    public Long getAmount() {
        return amount;
    }

    public Long getTransferId() {
        return transferId;
    }

    public Direction getDirection() {
        return direction;
    }
}
