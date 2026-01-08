package com.example.petshop;

import java.util.Date;

public class Cat extends Pet implements Pettable {
    public Cat(String name) {
        super(name); // call parent constructor
    }
    public Cat(String name, Date birthDate) {
        super(name, birthDate); // call parent constructor
    }
    @Override
    public String speak(){
        return "meow";
    }

    @Override
    public void pet(){
    }
}
