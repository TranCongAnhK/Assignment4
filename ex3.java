package assignment4;
import java.util.Scanner;
public class ex3 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int y = sc.nextInt();
        boolean leap = (y % 4 == 0 && y % 100 != 0) || (y % 400 == 0);
        System.out.println(leap ? y + " is a leap year" : y + " is not a leap year");
        sc.close();
    }
}
