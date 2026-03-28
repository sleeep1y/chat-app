package uz.pdp.homework_lesson_6;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class Homework2 {
    static void main() {
        BigDecimal usdToUzs = new BigDecimal("12500.00");  // 1 USD = 12500 UZS
        BigDecimal usdToEur = new BigDecimal("0.92");      // 1 USD = 0.92 EUR
        BigDecimal usdToRub = new BigDecimal("92.50");     // 1 USD = 92.50 RUB
        BigDecimal usdToGbp = new BigDecimal("0.79");      // 1 USD = 0.79 GBP

        BigDecimal amount = new BigDecimal("1.50"); // 1.50 USD

        BigDecimal toUzs = amount.multiply(usdToUzs).setScale(2, RoundingMode.HALF_UP);
        BigDecimal toEur = amount.multiply(usdToEur).setScale(2, RoundingMode.HALF_UP);
        BigDecimal toRub = amount.multiply(usdToRub).setScale(2, RoundingMode.HALF_UP);
        BigDecimal toGbp = amount.multiply(usdToGbp).setScale(2, RoundingMode.HALF_UP);

        String amountStr = amount.toString();
        String uzsStr    = toUzs.toString();
        String eurStr    = toEur.toString();
        String rubStr    = toRub.toString();
        String gbpStr    = toGbp.toString();

        System.out.println("Miqdor : " + amountStr + " | uzunlik: " + amountStr.length());
        System.out.println("USD    : " + uzsStr    + " | uzunlik: " + uzsStr.length());
        System.out.println("EUR    : " + eurStr    + " | uzunlik: " + eurStr.length());
        System.out.println("RUB    : " + rubStr    + " | uzunlik: " + rubStr.length());
        System.out.println("GBP    : " + gbpStr    + " | uzunlik: " + gbpStr.length());
    }
}
