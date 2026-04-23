// Create a simple calculator using switch case
import java.util.Scanner;
public class CALCULATOR {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("ENTER FIRST NO. N1 : ");
        double N1 = sc.nextDouble();
        System.out.println("ENTER SECOND NO. N2 : ");
        double N2 = sc.nextDouble();
        System.out.println("ENTER ANY OPERATOR : ");
         char op = sc.next().charAt(0);
         switch (op){
            case '+':
                System.out.println("ANSWER : " + (N1 + N2));
                break;
            case '-':
                System.out.println("Result = " + (N1 - N2));
                break;

            case '*':
                System.out.println("Result = " + (N1 * N2));
                break;

            case '/':
                if (N2 != 0)
                    System.out.println("Result = " + (N1 / N2));
                else
                    System.out.println("Error: Division by zero");
                break;
                case '%':
                System.out.println("Result = " + (N1 % N2));
                break;

            default:
                System.out.println("Invalid operator");
        }

        sc.close();

            }
         }


    
    

