import java.util.Scanner;

class CaseConversion {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();

        System.out.println(str.toUpperCase());
        System.out.println(str.toLowerCase());

        sc.close();
    }
}