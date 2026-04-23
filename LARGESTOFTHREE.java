//Find the largest of three numbers.
import java.util.Scanner;
public class LARGESTOFTHREE{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter first no F1 : ");
        int F1 = sc.nextInt();
        System.out.println("Enter second no F2 : ");
         int F2 = sc.nextInt();
         System.out.println("Enter third n0 F3 : ");
          int F3 = sc.nextInt();
          if (F1 > F2 && F1 > F3)
             System.out.println("FIRST NO. IS GREATER AMONG THESE THREE NO.");
            
          else if (F2 > F1 && F2 > F3)
               System.out.println("SECOND NO. IS GREATER AMONG THESE THREE NO.");
          
          else if (F3 > F1 && F3 > F2 )
            System.out.println("THRID NO. IS GREATER AMONG THESE THREE NO.");
          

        sc.close();

    }
}
