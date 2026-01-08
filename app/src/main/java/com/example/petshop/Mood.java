package com.example.petshop;

import java.util.Date;

public abstract class Mood {
    // Each mood should have a date, and getters and setters to access the date.

    private Date date;


    public Mood(Date date) {
        this.date = date;
    }

    public Mood() {
        this.date = new Date();
    }
    public Date getDate() {
        return date;
    }

    public void setDate(Date date) {
        this.date = date;
    }

    public abstract String emoji();
}

