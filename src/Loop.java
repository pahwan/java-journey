import java.util.Scanner;
public class Loop {
    public static void main(String[] args){
        Scanner scanner =  new Scanner((System.in));
        //1. Savings Table
        /*System.out.println("Enter saving amount:: ");
        int amounts = Integer.parseInt(scanner.nextLine());
        int firstMonth = amounts;

        for (int i = 1; i <= 12; i++){
            System.out.println("Savings for month-"+ i + " is Rs." + amounts);
            amounts += firstMonth;
        }

        //2. Multiplication Table
        System.out.println("Enter a number whose multiplication you need");
        int num = Integer.parseInt(scanner.nextLine());

        for (int i = 1; i <= 10; i++) {
            System.out.println(num + " * " + i + " = " + num*i);
        }
        */

        //3. sum numbers
        int sum = 0;
        System.out.println("Enter numbers to add:");
        int number = Integer.parseInt(scanner.nextLine());
        while(number != 0){
            sum += number;
            number = Integer.parseInt(scanner.nextLine());
        }
        System.out.println("total = "+ sum);
    }
}
