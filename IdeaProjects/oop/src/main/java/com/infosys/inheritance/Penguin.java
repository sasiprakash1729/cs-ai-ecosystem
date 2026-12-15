package com.infosys.inheritance;

public class Penguin extends Bird implements Swimmable {

    public Penguin(String name) {
        super(name);
    }

    @Override
    public void eat() {
        super.eat();
    }

    @Override
    public void swim() {
        System.out.println(this.getName() + " Swimming");
    }
}
