import java.util.Scanner;

class CheckKthBit {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();   // number
        int k = sc.nextInt();   // position (0-based)

        if((n & (1 << k)) != 0)
            System.out.println("Bit is SET");
        else
            System.out.println("Bit is NOT SET");

        sc.close();
    }
}