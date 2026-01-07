package com.example.petshop;

import java.util.Date;

public class Scorpion extends Pet {
    public Scorpion(String name) {
        super(name); // call parent constructor
    }
    public Scorpion(String name, Date birthDate) {
        super(name, birthDate); // call parent constructor
    }
    @Override
    public String speak(){
        return "hiss";
    }
}