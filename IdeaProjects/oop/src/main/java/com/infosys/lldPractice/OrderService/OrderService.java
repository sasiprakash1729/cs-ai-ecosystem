package com.infosys.lldPractice.OrderService;

public class OrderService {

    public OrderService() {}

    public String processOrder(Order order, Payment payment) throws Exception {

        if (order == null || order.getAmount() < 0.0) throw new RuntimeException("amount should be > 0");

        if (payment.pay(order.getAmount())) {
            return "Order Confirmed";
        }
        else {
            return "Payment Failed";
        }
    }


}
