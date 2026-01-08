package com.example.petshop;

public class Sad extends Mood {
    public Sad(Date date) {
        super(date);
    }

    @Override
    public String emoji() {
        return ":(";
    }
}
