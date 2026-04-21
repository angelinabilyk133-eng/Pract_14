package org.example;

import org.example.Task1.Book;
import org.example.Task1.ClassInfoPrinter;
import org.example.Task2.PaymentService;
import org.example.Task2.ServiceFactory;
import org.example.Task3.SetupFlow;
import org.example.Task3.StepRunner;

public class Main {
    public static void main(String[] args) {
        System.out.println("--- ЗАВДАННЯ 1 ---");
        ClassInfoPrinter.print(Book.class);

        System.out.println("--- ЗАВДАННЯ 2 ---");
        PaymentService cardService = ServiceFactory.create("org.example.Task2.CardPaymentService");
        PaymentService cashService = ServiceFactory.create("org.example.Task2.CashPaymentService");

        cardService.pay(1500);
        cashService.pay(450);
        System.out.println();

        System.out.println("--- ЗАВДАННЯ 3 ---");
        SetupFlow flow = new SetupFlow();
        StepRunner.run(flow);
    }
}