import java.util.Scanner;
public class Calculator{
    public static void main(String[]args){
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter first number: ");
        int a = Integer.parseInt(scanner.nextLine());

        System.out.println("Enter second number: ");
        int b = Integer.parseInt(scanner.nextLine());

        System.out.println("Operation to do? +,-,*,/ ");
        String op = scanner.nextLine();

        switch(op){
            case "+" -> System.out.println(a + " + " + b + " = " + (a+b));
            case "-" -> System.out.println(a + " - " + b + " = " + (a-b));
            case "*" -> System.out.println(a + " * " + b + " = " + (a*b));
            case "/" -> System.out.println(a + " / " + b + " = " + (a/b));
            default -> System.out.println("Wrong Symbol entered !!");
        }
    }
}