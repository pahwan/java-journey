
import java.util.Scanner;
public class LoginPage {
    public static void main(String[]args){
        Scanner scanner = new Scanner(System.in);
        String name = "Sagarmatha";
        String pinn = "8848";

        System.out.println("---Login Page---");
        System.out.print("Username: \n");
        String uname = scanner.nextLine();

        System.out.println("Enter your Pin:: ");
        String pin = scanner.nextLine();

         if(!(name.equals(uname)) && !(pinn.equals(pin))) System.out.println("Both incorrect");
         else if(!pinn.equals(pin)) System.out.println("Pin incorrect");
         else if(!name.equals(uname)) System.out.println("Username incorrect");
        else System.out.println("Login Successful !!");
    }
}
