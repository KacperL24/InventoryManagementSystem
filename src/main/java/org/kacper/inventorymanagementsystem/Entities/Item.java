package org.kacper.inventorymanagementsystem.Entities;

import jakarta.persistence.*;

@Entity
public class Item {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long code; // Unique Identifier

    private String name;
    private float weight;

    protected Item() {} // Required but not used.

    public Item(String name, float weight) {
        this.name = name;
        this.weight = weight;
    }

    public Long getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public float getWeight() {
        return weight;
    }
}