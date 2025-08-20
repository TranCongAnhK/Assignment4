package assignment4;
import java.util.Scanner;
public class ex8 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        double x = sc.nextDouble(), y = sc.nextDouble();
        String r;
        if(x > 0 && y > 0) r = "1st quadrant";
        else if(x < 0 && y > 0) r = "2nd quadrant";
        else if(x < 0 && y < 0) r = "3rd quadrant";
        else if(x > 0 && y < 0) r = "4th quadrant";
        else r = "On an axis";
        System.out.println(r);
        sc.close();
    }
}
