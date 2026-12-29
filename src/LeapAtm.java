import java.util.Scanner;
public class LeapAtm {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter the year you want to check: ");
        int year = Integer.parseInt(scanner.nextLine());

        if (year % 400 == 0) {
            System.out.println("Leap Year !!");
        } else if (year % 4 == 0 && year % 100 != 0) {
            System.out.println("Leap Year");
        } else System.out.println("Not a leap year !!");

        //2.ATM machine

        int balance = 1000;
        boolean running = true;

        while (running) {
            System.out.println("Choose among the following:");
            System.out.println("""
                    1. Deposit
                    2. Check balance
                    3. Withdraw
                    4. Exit""");
            int opt = Integer.parseInt(scanner.nextLine());

            switch (opt) {
                case 1 -> {
                    System.out.println("Deposit amount::");
                    int amt = Integer.parseInt(scanner.nextLine());
                    if (amt <= 0){
                        System.out.println("Invalid Amount");
                    } else{
                        balance += amt;
                        System.out.println("Current balance = " + balance);
                    }
                }

                case 2 -> {
                    System.out.println("You currently have Rs." + balance);
                }
                case 3 -> {
                    if (balance > 0) {
                        System.out.println("Withdraw Amount : ");
                        int withdrawable = Integer.parseInt(scanner.nextLine());
                        if (withdrawable <= 0) {
                            System.out.println("Amount must be above 0");
                        } else if (withdrawable > balance) {
                            System.out.println("Insufficient balance");
                        } else {
                            balance -= withdrawable;
                            System.out.println("Remaining balance: " + balance);
                        }
                    } else {
                        System.out.println("Insufficient amount");
                    }
                }
                case 4 -> {
                    System.out.println("Exited..");
                    running = false;
                }
                default -> System.out.println("Wrong credentials !!");
            }
        }
    }
}