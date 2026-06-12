// DIGITAL WALLET PAYMENT SYSTEM

import java.util.*;
class Wallet {
    private double balance;
    private static double cashbackRate = 0.02;
    public Wallet() {
        balance = 0;
    }
    public double getBalance() {
        return balance;
    }
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposited: " + amount);
        } else {
            System.out.println("Invalid deposit amount.");
        }
    }
    public void transferTo(Wallet receiver, double amount) {
        try {
            if (amount <= 0) {
                throw new IllegalArgumentException("Invalid transfer amount.");
            }
            if (balance < amount) {
                throw new Exception("Insufficient balance.");
            }
            balance -= amount;
            receiver.balance += amount;
            double cashback = amount * cashbackRate;
            balance += cashback;
            System.out.println("Transaction Successful!");
            System.out.println("Cashback Received: " + cashback);

        } catch (IllegalArgumentException e) {
            System.out.println("Transaction Failed: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Transaction Failed: " + e.getMessage());
        }
    }
    public static void setCashbackRate(double rate) {
        if (rate >= 0) {
            cashbackRate = rate;
        }
    }
    public static double getCashbackRate() {
        return cashbackRate;
    }
}
public class DigitalWalletSystem {
    public static void main(String[] args) {
        Wallet w1 = new Wallet();
        Wallet w2 = new Wallet();
        w1.deposit(1000);
        System.out.println("\nInitial Balance (W1): " + w1.getBalance());
        System.out.println("Initial Balance (W2): " + w2.getBalance());
        System.out.println("\nTransferring 300...");
        w1.transferTo(w2, 300);
        System.out.println("\nFinal Balance (W1): " + w1.getBalance());
        System.out.println("Final Balance (W2): " + w2.getBalance());
        System.out.println("\nAttempting Invalid Transfer...");
        w1.transferTo(w2, 2000);
    }
}
}
