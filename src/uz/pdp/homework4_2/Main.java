package uz.pdp.homework4_2;

public class Main {

    public static void main(String[] args) throws InterruptedException {

        BankAccount aliAccount  = new BankAccount("Ali",  10_000);
        BankAccount valiAccount = new BankAccount("Vali", 5_000);

        Runnable depositTask = () -> {
            for (int i = 0; i < 3; i++) {
                aliAccount.deposit(1_000);
            }
        };

        Runnable withdrawTask = () -> {
            for (int i = 0; i < 2; i++) {
                aliAccount.withdraw(2_000);
            }
        };

        Runnable transferTask = () -> {
            aliAccount.transfer(valiAccount, 3_000);
        };

        Thread t1 = new Thread(depositTask,  "Deposit-1");
        Thread t2 = new Thread(depositTask,  "Deposit-2");
        Thread t3 = new Thread(withdrawTask, "Withdraw-1");
        Thread t4 = new Thread(transferTask, "Transfer-1");

        t1.start();
        t2.start();
        t3.start();
        t4.start();

        t1.join();
        t2.join();
        t3.join();
        t4.join();

        System.out.println("\n===== Yakuniy balanslar =====");
        System.out.printf("%-6s: %.0f so'm%n", aliAccount.getOwner(),  aliAccount.getBalance());
        System.out.printf("%-6s: %.0f so'm%n", valiAccount.getOwner(), valiAccount.getBalance());
    }
}