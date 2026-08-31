package org.kacper.inventorymanagementsystem.Entities;

import jakarta.persistence.*;

@Entity
public class Pallet {
    @Id
    private String id;

    @ManyToOne
    @JoinColumn(name = "item_code")
    private Item item;
    private String location;
    private int quantity;

    protected Pallet() {} // Required but not used.

    public Pallet(String id, Item item, String location, int quantity) {
        this.id = id;
        this.item = item;
        this.location = location;
        this.quantity = quantity;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public String getId() {
        return id;
    }

    public Item getItem() {
        return item;
    }

    public String getLocation() {
        return location;
    }

    public float getQuantity() {
        return quantity;
    }
}