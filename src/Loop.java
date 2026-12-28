import java.util.Scanner;
public class Loop {
    public static void main(String[] args){
        Scanner scanner =  new Scanner((System.in));
        //1. Savings Table
        System.out.println("Enter saving amount:: ");
        int amounts = Integer.parseInt(scanner.nextLine());
        int firstMonth = amounts;

        for (int i = 1; i <= 12; i++){
            System.out.println("Savings for month-"+ i + " is Rs." + amounts);
            amounts += firstMonth;
        }
    }
}
