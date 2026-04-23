//Find the roots of a quadratic equation.
import java.util.Scanner;

public class FINDROOTS {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        //ax^2 + bx + c = 0
        System.out.print("Enter the coefficient x^2 : ");
        double a = sc.nextDouble();
        System.out.print("Enter coefficient of x : ");
        double b = sc.nextDouble();
        System.out.print("Enter the constant term : ");
        double c = sc.nextDouble();
        double D =  b*b - 4*a*c;
        if(D>0){
            double R1 = -b + Math.sqrt(D)/ (2*a);
            double R2 = -b - Math.sqrt(D)/ (2*a);
            System.out.println("The roots are: " + R1 + " and " + R2);
        }
        else if(D == 0){
            double R = -b / (2*a);
            System.out.println("The root is: " + R);
        }
        else if(D<0){
             double realPart = -b / (2 * a);
            double imaginaryPart = Math.sqrt(-D) / (2 * a);
        
            System.out.println("The equation has imaginary root.");
            System.out.println("real part of R1 : " + realPart + " and imaginary part is : " + imaginaryPart);
            System.out.println("real part of R2 : " + realPart + " and imaginary part is : " + imaginaryPart);
        }
            sc.close();
        }

        }

    
    
    

