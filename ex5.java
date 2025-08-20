package assignment4;
import java.util.Scanner;
public class ex5 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int d = sc.nextInt();
        String s;
        switch(d){
            case 1: s = "Sunday"; break;
            case 2: s = "Monday"; break;
            case 3: s = "Tuesday"; break;
            case 4: s = "Wednesday"; break;
            case 5: s = "Thursday"; break;
            case 6: s = "Friday"; break;
            case 7: s = "Saturday"; break;
            default: s = "Invalid number";
        }
        System.out.println(s);
        sc.close();
    }
}
