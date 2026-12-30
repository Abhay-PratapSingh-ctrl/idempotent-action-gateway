package com.abhay.gateway;

import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.Instant;
import java.util.Date;

@Entity
@Table(name="transfers")
public class Transfer {
    @Id
    @GeneratedValue (strategy= GenerationType.IDENTITY)
    private Long id;

    public Long getId() {
        return id;
    }

    private Long amount;
    private Long fromAccountId;
    private Long toAccountId;
@CreationTimestamp
    private Instant createdAt;

    public Transfer() {

    }
    public Transfer(Long fromAccountId, Long toAccountId, Long amount) {
        this.fromAccountId = fromAccountId;
        this.toAccountId = toAccountId;
        this.amount=amount;
    }

    public Long getAmount() {
        return amount;
    }

    public Long getFromAccountId() {
        return fromAccountId;
    }

    public Long getToAccountId() {
        return toAccountId;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }
}
