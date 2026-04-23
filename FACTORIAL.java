//Calculate the factorial of a number.
import java.util.Scanner;
public class FACTORIAL {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("ENTER A NUMBER : ");
        int N = sc.nextInt();
        int fact = 1;
        for(int i = 1; i <= N; i++){
            fact = fact * i;
        }
        System.out.println("FACTORIAL OF " + N + " IS : " + fact);
        sc.close();
    }
    
}
