//Check if a number is even or odd (using modulus operator).
import java.util.Scanner;

public class EOROBYMODULUS {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("enter a number N: ");
        int N = sc.nextInt();
        if (N % 2 == 0){
            System.out.println("entered number is even N:" + N);

        }
        else
            System.out.println("entered number is odd N:" + N);

    sc.close();

    }
    
}
