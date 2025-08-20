
package assignment4;
    import java.util.Scanner;
public class ex1 {
    public static void main(String[] args) {
        Scanner A = new Scanner(System.in);
        System.out.print("Nhap n: ");
        int a = A.nextInt();
        if(a%2==0){
            System.out.println("-> La so chan");
        }else{
            System.out.println("-> La so le");
        }
    }
    
}