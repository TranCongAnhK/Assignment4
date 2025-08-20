package assignment4;

import java.util.Scanner;
public class ex10 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        double a = sc.nextDouble(), b = sc.nextDouble(), c = sc.nextDouble();
        if(a + b > c && a + c > b && b + c > a){
            if(a == b && b == c) System.out.println("Equilateral");
            else if(a == b || a == c || b == c) System.out.println("Isosceles");
            else System.out.println("Scalene");
        } else System.out.println("Not a triangle");
        sc.close();
    }
}
