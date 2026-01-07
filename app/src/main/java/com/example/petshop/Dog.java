package com.example.petshop;

import java.util.Date;

public class Dog extends Pet implements Pettable {
    public Dog(String name) {
        super(name); // call parent constructor
    }
    public Dog(String name, Date birthDate) {
        super(name, birthDate); // call parent constructor
    }
    @Override
    public String speak(){
        return "bark";
    }

    @Override
    public Void pet(){
        return null;
    }

}