package assignment4;

import java.util.Scanner;
public class ex11 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        double a = sc.nextDouble(), b = sc.nextDouble(), c = sc.nextDouble();
        if(a == 0){
            if(b == 0) System.out.println(c == 0 ? "Infinite solutions" : "No solution");
            else System.out.println("x = " + (-c / b));
        } else {
            double d = b*b - 4*a*c;
            if(d < 0) System.out.println("No real roots");
            else if(d == 0) System.out.println("x1 = x2 = " + (-b / (2*a)));
            else {
                double x1 = (-b + Math.sqrt(d)) / (2*a);
                double x2 = (-b - Math.sqrt(d)) / (2*a);
                System.out.println("x1 = " + x1 + ", x2 = " + x2);
            }
        }
        sc.close();
    }
}
