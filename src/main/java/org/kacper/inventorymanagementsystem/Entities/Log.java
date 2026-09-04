package org.kacper.inventorymanagementsystem.Entities;

import java.time.LocalDateTime;
import jakarta.persistence.*;

@Entity
public class Log {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private int id;

    @ManyToOne
    @JoinColumn(name = "account")
    private UserProfile recipient;
    private String palletCode;
    private String message;
    private LocalDateTime date;

    protected Log() {}

    public Log(UserProfile recipient, String palletCode, String message) {
        this.recipient = recipient;
        this.palletCode = palletCode.toString();
        this.message = message;

        this.date = LocalDateTime.now();
        System.out.println(date.toString());
    }

    public int getId() {
        return id;
    }

    public UserProfile getRecipient() {
        return recipient;
    }

    public String getPalletCode() {
        return palletCode;
    }

    public String getMessage() {
        return message;
    }

    public LocalDateTime getDate() {
        return date;
    }
}
