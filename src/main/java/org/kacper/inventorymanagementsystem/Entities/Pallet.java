package org.kacper.inventorymanagementsystem.Entities;

import jakarta.persistence.*;

@Entity
public class Pallet {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private String id;

    @ManyToOne
    @JoinColumn(name = "item_code")
    private Item item;
    private String location;
    private float totalWeight; // Quantity will be measured in weight.

    protected Pallet() {} // Required but not used.

    public Pallet(String id, Item item, String location, float totalWeight) {
        this.id = id;
        this.item = item;
        this.location = location;
        this.totalWeight = totalWeight;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public void setTotalWeight(float totalWeight) {
        this.totalWeight = totalWeight;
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

    public float getTotalWeight() {
        return totalWeight;
    }
}