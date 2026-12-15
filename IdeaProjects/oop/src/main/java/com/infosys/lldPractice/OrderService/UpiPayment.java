package com.infosys.lldPractice.OrderService;

public class UpiPayment implements Payment {
    public UpiPayment() {}

    @Override
    public boolean pay(Double amount) {
        return true;
    }
}
