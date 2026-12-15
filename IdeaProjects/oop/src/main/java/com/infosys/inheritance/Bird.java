package com.infosys.inheritance;

public class Bird  {
    private String name;

    public Bird(String name) {
        this.name = name;
    }

    public void eat() {
        System.out.println("Bird Eating");
    }

    public String getName() {
        return name;
    }
}
