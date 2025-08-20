package assignment4;
import java.util.Scanner;
public class ex2 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int age = sc.nextInt();
        String g;
        if(age < 0) g = "Invalid age";
        else if(age <= 12) g = "Child";
        else if(age <= 19) g = "Teenager";
        else if(age <= 59) g = "Adult";
        else g = "Senior";
        System.out.println(g);
        sc.close();
    }
}
