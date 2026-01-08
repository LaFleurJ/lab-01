package com.example.petshop;

public class Happy extends Mood{

    public Happy() {
        super();
    }

    public Happy(Date date) {
        super(date);
    }

    @Override
    public String emoji() {
        return ":)";

    }
}
