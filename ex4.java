package assignment4;
import java.util.Scanner;
public class ex4 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        double b = sc.nextInt();
        char op = sc.next().charAt(0);
        switch(op){
            case '+': System.out.println(a + " + " + b + " = " + (a + b)); break;
            case '-': System.out.println(a + " - " + b + " = " + (a - b)); break;
            case '*': System.out.println(a + " * " + b + " = " + (a * b)); break;
            case '/':
                if(b == 0) System.out.println("Division by zero");
                else System.out.println(a + " / " + b + " = " + (a / b));
                break;
            default: System.out.println("Invalid operator");
        }
        sc.close();
    }
}
