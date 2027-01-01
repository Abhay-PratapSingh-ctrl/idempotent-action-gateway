package com.abhay.gateway;
import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;
import java.time.Instant;

@Entity //this tells it maps to the table
@Table(name= "accounts") // it names the table else jpa will guess the name form the name of the class
public class Account {
    @Id // this means that id is the primary key
    @GeneratedValue(strategy = GenerationType.IDENTITY) // he database generates the value. It matches your GENERATED ALWAYS AS IDENTITY column, so your code never supplies an id.

    private long id;
    private String owner;
    private String currency;
    @CreationTimestamp
    private Instant createdAt;

    public Long getId() {
        return id;
    }

    public String getOwner() {
        return owner;
    }

    public String getCurrency() {
        return currency;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public Account() {
    }
    public Account(String owner, String currency) {
        this.owner=owner;
        this.currency=currency;
    }

}

//With validate, Hibernate compared your Account class to the real accounts table. With the field renamed to ownerName, it looks for a column owner_name, which doesn't exist.