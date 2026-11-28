package ru.itis.inf601.lab1_12.payment;

public class PayByQRCode implements IPaymentSystem {
    private String phoneNumber;
    private String bankName;

    public PayByQRCode(String phoneNumber, String bankName) {
        this.phoneNumber = phoneNumber;
        this.bankName = bankName;
    }

    @Override
    public void pay(int sum, String account) {
        System.out.println("Осуществлён платёж на сумму: " + sum +
                "\nНомер телефона получателя: " + account +
                "\nБанк: " + bankName +
                "\nТелефон отправителя: " + phoneNumber);
    }
}
