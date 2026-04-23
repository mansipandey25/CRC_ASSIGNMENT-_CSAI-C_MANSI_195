
//Convert temperature from Celsius to Fahrenheit (and vice versa)

import java.util.Scanner;

public class TEMPRATURECONVERSION {
    public static void main(String[] args) {
        
    
        Scanner sc = new Scanner(System.in);

        // Celsius to Fahrenheit
        System.out.print("Enter temperature in Celsius: ");
        int c = sc.nextInt();
        double f = (9.0/5) * c + 32;
        System.out.println("Fahrenheit: " + f);

        // Fahrenheit to Celsius
        System.out.print("Enter temperature in Fahrenheit: ");
        int f2 = sc.nextInt();
        double c2 = (5.0/9) * (f2 - 32);
        System.out.println("Celsius: " + c2);

    sc.close();
    
    }
}

