import java.util.Scanner;

class ConcatenateString {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String a = sc.nextLine();
        String b = sc.nextLine();

        String result = a + b;

        System.out.println(result);
        sc.close();
    }
}