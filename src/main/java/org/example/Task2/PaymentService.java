package org.example.Task2;

public interface PaymentService {
    void pay(int amount);
}

class CashPaymentService implements PaymentService {
    @Override
    public void pay(int amount) {
        System.out.println("Оплата " + amount + " грн ГОТІВКОЮ успішна.");
    }
}

class CardPaymentService implements PaymentService {
    @Override
    public void pay(int amount) {
        System.out.println("Оплата " + amount + " грн через КАРТКУ успішна.");
    }
}
