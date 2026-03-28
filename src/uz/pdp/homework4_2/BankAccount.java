package uz.pdp.homework4_2;

public class BankAccount {

    private String owner;
    private double balance;
    private final Object transferLock = new Object();

    public BankAccount(String owner, double initialBalance) {
        this.owner = owner;
        this.balance = initialBalance;
    }

    public synchronized void deposit(double amount) {
        if (amount <= 0) throw new IllegalArgumentException("Miqdor musbat bo'lishi kerak");
        balance += amount;
        System.out.printf("[%s] +%.0f so'm | Balans: %.0f%n",
                Thread.currentThread().getName(), amount, balance);
    }

    public synchronized void withdraw(double amount) {
        if (amount > balance) {
            System.out.printf("[%s] Mablag' yetarli emas!%n",
                    Thread.currentThread().getName());
            return;
        }
        balance -= amount;
        System.out.printf("[%s] -%.0f so'm | Balans: %.0f%n",
                Thread.currentThread().getName(), amount, balance);
    }

    public void transfer(BankAccount target, double amount) {
        System.out.printf("[%s] O'tkazma boshlandi...%n",
                Thread.currentThread().getName());

        synchronized (transferLock) {
            if (this.balance >= amount) {
                this.balance -= amount;
                target.balance += amount;
                System.out.printf("[%s] %.0f so'm o'tkazildi: %s → %s%n",
                        Thread.currentThread().getName(), amount,
                        this.owner, target.owner);
            } else {
                System.out.printf("[%s] O'tkazma uchun mablag' yetarli emas!%n",
                        Thread.currentThread().getName());
            }
        }

        System.out.printf("[%s] O'tkazma yakunlandi.%n",
                Thread.currentThread().getName());
    }

    public synchronized double getBalance() {
        return balance;
    }

    public String getOwner() {
        return owner;
    }
}