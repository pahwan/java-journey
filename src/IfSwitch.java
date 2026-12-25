import java.util.Scanner;

public class IfSwitch {
    public static void main(String[]args){
        Scanner scanner = new Scanner(System.in);

        //1. Even-Odd
        System.out.println("Enter any number: ");
        int num1 = Integer.parseInt(scanner.nextLine());
        if (num1 % 2 == 0){
            System.out.println(num1 + " is an even number.");
        } else {
            System.out.println(num1 + " is an odd number.");
        }

        //2. Grading System
        System.out.println("Enter your marks: ");
        float marks = Float.parseFloat(scanner.nextLine());
        if(marks < 0 || marks > 100){
            System.out.println("Invalid marks entered !!");
        } else if(marks >= 90) {
            System.out.println("Grade A");
        }
        else if(marks >= 75){
            System.out.println("Grade B");
        } else if(marks >= 40){
            System.out.println("Grade C");
        } else{
            System.out.println("Grade Fail :(");
        }
    }
}
