package com.infosys.lldPractice.OrderService;

public class CashPayment implements Payment {

    CashPayment() {}

    @Override
    public boolean pay(Double amount) {
        return true;
    }
}
