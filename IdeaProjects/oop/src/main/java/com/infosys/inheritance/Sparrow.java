package com.infosys.inheritance;

public class Sparrow extends Bird implements Flyable {

    public Sparrow(String name) {
        super(name);
    }

    @Override
    public void eat() {
        super.eat();
    }

    @Override
    public void fly() {
        System.out.println(this.getName() + " Flying");
    }
}
