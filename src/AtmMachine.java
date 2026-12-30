import java.util.Scanner;
public class AtmMachine {
    public static void main(String[]args){
        Scanner scanner = new Scanner(System.in);

        int original = 8848;
        int balance = 500;
        int attempts = 0;
        boolean unlocked = false;

        while(attempts < 3 && !unlocked) {
            System.out.println("Enter your 4 digit PIN: ");
            int pin = Integer.parseInt(scanner.nextLine());
            if (original == pin) unlocked = true;
            else {
                attempts++;
                System.out.println("Wrong pin");
            }
        }
        if (!unlocked) System.out.println("Card locked !!");

        while(unlocked){
                 System.out.println("""
                         Choose among the following:
                         1. Check Balance
                         2. Withdraw
                         3. Deposit
                         4. Exit""");

                 int num = Integer.parseInt(scanner.nextLine());
                 switch (num){
                     case 1 -> System.out.println("You have Rs." + balance);

                     case 2 -> {
                         System.out.println("How much do you need in your pocket? ");
                         int withdrawable = Integer.parseInt(scanner.nextLine());

                         if (withdrawable <= 0){
                             System.out.println("Please enter valid amount");
                         } else if(withdrawable > balance) {
                             System.out.println("Insufficient balance !");
                         }else if(withdrawable % 500 == 0){
                             System.out.println("Enjoy with your cash !!");
                             balance -= withdrawable;
                         } else System.out.println("Please enter 500's only !");
                     }

                     case 3 -> {
                         System.out.println("Deposit amount:");
                         int deposit = Integer.parseInt(scanner.nextLine());
                         if(deposit <= 0) System.out.println("Amount must be greater than 0.");
                         else{
                             System.out.println("Deposit Successful !!");
                             balance += deposit;
                         }
                     }
                     case 4 -> {
                         System.out.println("Bye Bye!!");
                         unlocked = false;
                     }
                     default -> System.out.println("Wrong Input!!");
                 }
             }
        }
    }
