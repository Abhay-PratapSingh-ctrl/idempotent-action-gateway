package com.abhay.gateway;
import jakarta.persistence.*;

import java.util.Date;

@Entity //this tells it maps to the table
@Table(name= "accounts") // it names the table else jpa will guess the name form the name of the class
public class Account {
    @Id // this means that id is the primary key
    @GeneratedValue(strategy = GenerationType.IDENTITY) // he database generates the value. It matches your GENERATED ALWAYS AS IDENTITY column, so your code never supplies an id.

    private long id;
    private String owner;
    private String currency;
    private Date createdAt;

    public long getId() {
        return id;
    }

    public String getOwner() {
        return owner;
    }

    public String getCurrency() {
        return currency;
    }

    public Date getCreatedAt() {
        return createdAt;
    }

    public Account() {
    }
}
