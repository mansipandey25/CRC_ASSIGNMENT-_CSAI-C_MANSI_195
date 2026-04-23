import java.util.Scanner;
public class EOROBYBITWISE{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the nno. N :");
        int N = sc.nextInt();
        if( (N & 1) == 0){
             System.out.println("entered number is even N:" + N);

        }
        else
               System.out.println("entered number is odd N:" + N);
    sc.close();


    }

}