import java.util.Scanner;

public class StudentProfile {
    public static void main(String[]args){
        Scanner scanner = new Scanner(System.in);

        System.out.println("---Collecting data---");

        System.out.println("What is your name?");
        String name = scanner.nextLine();

        System.out.println("Age please: ");
        int age = Integer.parseInt(scanner.nextLine());

        boolean isAdult = age>=18;
        System.out.println("What is your tuition fees yearly?");
        double fees = Double.parseDouble(scanner.nextLine());

        System.out.println("------Your Details are------");
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Fees in euros: " + fees);
        System.out.println("It is "+isAdult+" that you're above 18.");

    }
}
