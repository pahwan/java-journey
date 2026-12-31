public class Methods {

    static void sayHello(){
        System.out.println("Hello guys !!");
    }

    static void greet(String name){
        System.out.println("Good morning, "+ name);
    }

    static void printLine(){
        System.out.println("----------");
    }

    static void printAge(String named, int age){
        System.out.println(named + " is "+ age + " years old.");
    }
    static void printTable(int num){
        for(int i = 1; i <=10; i++){
            System.out.println(num + " * "+ i +" = "+ num*i);
        }
    }
    public static void main(String[] args){
        sayHello();
        sayHello();
        printLine();
        greet("Pawan");
        greet("Java");
        printLine();
        printAge("Pawan", 22);
        printAge("Gordan", 21);
        printLine();
        printTable(12);
        printLine();
        printTable(19);
    }
}
