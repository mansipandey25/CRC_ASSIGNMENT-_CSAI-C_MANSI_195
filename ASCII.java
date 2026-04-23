//Calculate the ASCII value of a character.
import java.util.Scanner;

public class ASCII {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("enter a character C : ");
        char C = sc.next().charAt(0);
        int asciivalue = (int) C;
        System.out.println("ASCII value of the character C :" + asciivalue);
        sc.close();

    }
    
}
