// DIGITAL WALLET PAYMENT SYSTEM

import java.util.*;

class User {

    private String name;
    private int id;

    public User(String name, int id) {
        this.name = name;
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public int getId() {
        return id;
    }

    public void show() {
        System.out.println("Name : " + name);
        System.out.println("ID   : " + id);
    }
}
class Wall extends User {
    private double bal;
    static double cash = 0.02;

    public Wall(String name, int id) {
        super(name, id);
        bal = 0;
    }
    public double getBal() {
        return bal;
    }
    public void dep(double amt) {

        if (amt > 0) {
            bal += amt;
            System.out.println("Deposit Done : " + amt);
        } else {
            System.out.println("Invalid Amount");
        }
    }
    public void with(double amt) {
        try {
            if (amt <= 0) {
                throw new IllegalArgumentException("Invalid Amount");
            }
            if (bal < amt) {
                throw new Exception("Low Balance");
            }
            bal -= amt;
            System.out.println("Withdraw Done : " + amt);
        } catch (Exception e) {
            System.out.println("Error : " + e.getMessage());
        }
    }
    public void send(Wall r, double amt) {
        try {

            if (amt <= 0) {
                throw new IllegalArgumentException("Invalid Amount");
            }

            if (bal < amt) {
                throw new Exception("Low Balance");
            }

            bal -= amt;

            r.bal += amt;

            double cb = amt * cash;

            bal += cb;

            System.out.println("Transfer Success");
            System.out.println("Cashback : " + cb);

        } catch (Exception e) {

            System.out.println("Error : " + e.getMessage());
        }
    }

    @Override
    public void show() {

        super.show();

        System.out.println("Balance : " + bal);
    }
}
public class project {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        Wall[] u = new Wall[2];
        u[0] = new Wall("Aman", 101);
        u[1] = new Wall("Rahul", 102);
        int ch;
        do {
            System.out.println("\n1 Deposit");
            System.out.println("2 Withdraw");
            System.out.println("3 Transfer");
            System.out.println("4 Show");
            System.out.println("5 Exit");
            System.out.print("Enter Choice : ");
            ch = sc.nextInt();
            switch (ch) {
                case 1:
                    System.out.print("User (0/1) : ");
                    int d = sc.nextInt();
                    System.out.print("Amount : ");
                    double da = sc.nextDouble();
                    u[d].dep(da);
                    break;
                case 2:
                    System.out.print("User (0/1) : ");
                    int w = sc.nextInt();
                    System.out.print("Amount : ");
                    double wa = sc.nextDouble();
                    u[w].with(wa);
                    break;
                case 3:
                    System.out.print("Sender (0/1) : ");
                    int s = sc.nextInt();
                    System.out.print("Receiver (0/1) : ");
                    int r = sc.nextInt();
                    System.out.print("Amount : ");
                    double ta = sc.nextDouble();
                    u[s].send(u[r], ta);
                    break;
                case 4:
                    for (int i = 0; i < u.length; i++) {
                        System.out.println("\nUser " + i);
                        u[i].show();
                    }
                    break;
                case 5:
                    System.out.println("Exit");
                    break;
                default:
                    System.out.println("Wrong Choice");
            }
        } while (ch != 5);
    }
}