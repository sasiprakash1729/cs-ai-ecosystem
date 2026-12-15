package com.infosys.lldPractice.abstractClass;

public abstract class Shape {

    private final String color;
    Shape(String color) {
        this.color = color;
    }

    public void printSummary() {
        System.out.println(color + " shape | Area = " + area());
    }

    abstract double area();

}
