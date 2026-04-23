//Calculate Simple Interest and Compound Interest.
import java.util.Scanner;;
public class CONVERSIONSIANDCI{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the principal amount P:");
        double P = sc.nextDouble();
        System.out.println("enter the rate of intresert R:");
        double R = sc.nextDouble();
        System.out.println("enter the time period T:");
        double T = sc.nextDouble();
        //simple intrsest
        double SI = (P * R * T) / 100;
        //compound interest
        double CI = P * Math.pow((1 + R / 100), T) - P;
        System.out.println("Simple Interest: " + SI);
        System.out.println("Compound Interest: " + CI);
        sc.close();
    }
    



}
