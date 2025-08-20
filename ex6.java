package assignment4;
import java.util.Scanner;
public class ex6 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        double s = sc.nextDouble();
        String g;
        if(s < 0 || s > 10) g = "Invalid";
        else if(s >= 9.0) g = "Excellent";
        else if(s >= 8.0) g = "Good";
        else if(s >= 6.5) g = "Fair";
        else if(s >= 5.0) g = "Average";
        else g = "Fail";
        System.out.println(g);
        sc.close();
    }
}
