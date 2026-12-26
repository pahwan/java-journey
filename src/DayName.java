import java.util.Scanner;

public class DayName {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter a number for a day:: ");
        int num = Integer.parseInt(scanner.nextLine());

        switch (num) {
            case 1 -> System.out.println("Sunday");
            case 2 -> System.out.println("Monday");
            case 3 -> System.out.println("Tuesday");
            case 4 -> System.out.println("Wednesday");
            case 5 -> System.out.println("Thursday");
            case 6 -> System.out.println("Friday");
            case 7 -> System.out.println("Saturday");
            default -> System.out.println("Invalid Day !!");
        }

        switch (num) {
            case 1,7 -> System.out.println("Weekends");
            case 2,3,4,5,6 -> System.out.println("Weekdays!!");
            default -> System.out.println("No Such days!!");
        }


    }
}
