package com.infosys.lldPractice.OrderService;

public class Order {

    private Integer id;
    private String name;
    private Double amount;

    public Order(Integer id, String name, Double amount) {
        this.id = id;
        this.name = name;
        this.amount = amount;
    }

    public String getName() {
        return name;
    }

    public Double getAmount() {
        return amount;
    }

    public Integer getId() {
        return id;
    }
}
