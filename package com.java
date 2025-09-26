package com.learning;

public class Main {
    public static void main(String[] args) {
        // สร้างกระปุกออมสินใหม่
        PiggyBank bank = new PiggyBank("น้องพอใจ");

        // ดูเงินครั้งแรก (ควรเป็น 0)
        bank.showMoney();

        // หยอดเงิน 2-3 ครั้ง
        bank.addMoney(20);
        bank.addMoney(50);
        bank.addMoney(100);

        // ดูเงินครั้งสุดท้าย
        bank.showMoney();
    }
}
