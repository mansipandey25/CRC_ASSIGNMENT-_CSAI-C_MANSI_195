//Check if a character is a vowel or consonant.
import java.util.Scanner;
public class CHECKCHAR{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("ENTER ANY RANDOM CHARACTER C : ");
        char C = sc.next().charAt(0);
        if(C == 'A' || C == 'E' || C == 'I' || C == 'O' || C == 'U' || C == 'a' || C == 'e' || C == 'i' || C == 'o' || C == 'u')
            System.out.println("THE CHARACTER IS A VOWEL");
        else
            System.out.println("THE CHARACTER IS A CONSONANT");
        sc.close();
    }
}