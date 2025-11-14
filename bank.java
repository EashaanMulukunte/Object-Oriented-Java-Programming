import java.util.Scanner;

class Account {
    String customername;
    int accno;
    String acctype;
    double balance;

    Account(String name, int acc_no, String type, double bal) {
        customername = name;
        accno = acc_no;
        acctype = type;
        balance = bal;
    }

    void deposit(double amount) {
        balance += amount;
        System.out.println("Deposited: " + amount);
        displaybalance();
    }

    void displaybalance() {
        System.out.println("Current balance: " + balance);
    }

    void withdraw(double amount) {
        if (amount > balance) {
            System.out.println("Insufficient balance.");
        } else {
            balance -= amount;
            System.out.println("Withdrawn amount: " + amount);
            displaybalance();
        }
    }
}

class savings extends Account {
    final double int_rate = 0.05;

    savings(String name, int acc_no, double bal) {
        super(name, acc_no, "Savings", bal);
    }

    void computeinterest(int years) {
        double interest = balance * Math.pow((1 + int_rate), years) - balance;
        balance += interest;
        System.out.println("Interest of " + String.format("%.2f", interest) + " added for " + years + " year(s).");
        displaybalance();
    }

    void withdraw(double amount) {
        super.withdraw(amount);
    }
}

class current extends Account {
    final double min_bal = 1000;
    final double ser_charge = 100;

    current(String name, int acc_no, double bal) {
        super(name, acc_no, "Current", bal);
    }

    void checkminbal() {
        if (balance < min_bal) {
            System.out.println("Balance below minimum!");
            System.out.println("Service charge of " + ser_charge + " imposed.");
            balance -= ser_charge;
        }
    }

    void withdraw(double amount) {
        if (amount > balance) {
            System.out.println("Insufficient balance");
        } else {
            balance -= amount;
            System.out.println("Withdrawn: " + amount);
            checkminbal();
            displaybalance();
        }
    }
}

public class bank {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter customer name: ");
        String name = sc.nextLine();
        System.out.println("Enter account number: ");
        int acc_no = sc.nextInt();
        System.out.println("Enter 1 for savings, 2 for current:");
        int choice = sc.nextInt();
        System.out.println("Enter initial balance: ");
        double balance = sc.nextDouble();

        Account account;
        if (choice == 1) {
            account = new savings(name, acc_no, balance);
        } else {
            account = new current(name, acc_no, balance);
        }

        int option;
        do {
            System.out.println("\n-- Menu --\n");
            System.out.println("1. Deposit\n2. Withdraw\n3. Display balance");
            if (account instanceof savings) {
                System.out.println("4. Compute and deposit interest");
            }
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            option = sc.nextInt();

            switch (option) {
                case 1:
                    System.out.print("Enter amount to deposit: ");
                    double dep = sc.nextDouble();
                    account.deposit(dep);
                    break;

                case 2:
                    System.out.print("Enter amount to withdraw: ");
                    double wd = sc.nextDouble();
                    account.withdraw(wd);
                    break;

                case 3:
                    account.displaybalance();
                    break;

                case 4:
                    if (account instanceof savings) {
                        System.out.print("Enter no. of years: ");
                        int yrs = sc.nextInt();
                        ((savings) account).computeinterest(yrs);
                    } else {
                        System.out.println("Invalid option for current account");
                    }
                    break;

                case 5:
                    System.out.println("Exiting...");
                    break;

                default:
                    System.out.println("Invalid choice");
            }
        } while (option != 5);

        sc.close();
    }
}
