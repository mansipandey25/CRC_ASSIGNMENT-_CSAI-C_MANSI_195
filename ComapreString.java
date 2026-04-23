import java.util.Scanner;

class CompareString {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String a = sc.nextLine();
        String b = sc.nextLine();

        if(a.equals(b))
            System.out.println("Equal");
        else
            System.out.println("Not Equal");

        sc.close();
    }
}