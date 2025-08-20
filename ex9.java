package assignment4;

import java.util.Scanner;
public class ex9 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        double n = sc.nextDouble();
        double a = n >= 0 ? n : -n;
        System.out.println(a);
        sc.close();
    }
}
