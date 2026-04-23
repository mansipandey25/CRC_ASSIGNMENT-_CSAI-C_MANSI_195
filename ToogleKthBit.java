import java.util.Scanner;

class ToggleKthBit {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int k = sc.nextInt();

        int result = n ^ (1 << k);

        System.out.println("After Toggle: " + result);

        sc.close();
    }
}