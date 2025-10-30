package ru.netology.qa.cycles.service;

public class main {
    public static void main(String[] args) {
        int income = 100_000;// доход
        int expenses = 60_000;//расходы
        int threshold = 150_000;//мин сумма для отдыха

        SqrtService service = new SqrtService();
        service.calculate(income, expenses, threshold);
        System.out.println(service.calculate(income, expenses, threshold));
    }


}
