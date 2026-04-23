//Check if a year is a leap year
import java.util.Scanner;
public class LEAPYEAR{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("ENTER A RONDOM YEAR Y : ");
        int Y = sc.nextInt();
        if((Y % 4 == 0 && Y % 100 != 0) || (Y % 400 == 0))
            System.out.print("THIS YEAR IS A LEAP YEAR");
        else
             System.out.print("THIS YEAR IS NOT  A LEAP YEAR");
           
        sc.close();

    }
}