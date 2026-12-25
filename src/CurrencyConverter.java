import java.util.Scanner;

public class CurrencyConverter {
    public static void main(String[]args){
        Scanner scanner = new Scanner(System.in);

        System.out.print("Tuition Fees in euro: ");
        double euros = Double.parseDouble(scanner.nextLine());

        System.out.print("Oh! You gotcha pay "+ euros + " euros in total.\n");

        System.out.print("Do you know how many rupees for 1 euro? ");
        double rate = Double.parseDouble(scanner.nextLine());

        double rupees = euros * rate;
        System.out.print("Your total cost shall be: RS." + rupees);
    }
}
