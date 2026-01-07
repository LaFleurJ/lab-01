package com.example.petshop;

import java.util.Date;
// still learning Java and looked at how to extend here https://www.w3schools.com/java/ref_keyword_extends.asp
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
    public Void pet(){
        return null;
    }
}
