package org.kacper.inventorymanagementsystem.Entities;

import jakarta.persistence.*;

@Entity
public class Item {
    @Id
    private Long code; // Unique Identifier

    private String name;
    private float weight;

    protected Item() {} // Required but not used.

    public Item(Long code, String name, float weight) {
        this.code = code;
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