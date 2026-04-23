//Calculate the area and circumference of a circle.
import java.util.Scanner;

public class CIRCLE {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        System.err.println("enter radius R:");
        int R = sc.nextInt();
        double C= 2* .14 * R;
        double A = 3.14 * R * R;
        System.out.println("circumference of a circle C:" +C);
        System.out.println("area of a circle A:" +A);
        sc.close();
    }
    
}
