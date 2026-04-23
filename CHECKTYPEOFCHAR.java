// Check if a character is an alphabet, digit, or special character.
import java.util.Scanner;
public class CHECKTYPEOFCHAR {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("ENTER ANYTHING FROM THE KEYBOARD : ");
        char ch = sc.next().charAt(0);
        if((ch >= 'A' && ch <= 'Z') || (ch >= 'a' && ch <= 'z')) {
            System.out.println("The character is an alphabet.");
        } else if(ch >= '0' && ch <= '9') {
            System.out.println("The character is a digit.");
        } else {
            System.out.println("The character is a special character.");
        }
        sc.close();
    }
    
}
