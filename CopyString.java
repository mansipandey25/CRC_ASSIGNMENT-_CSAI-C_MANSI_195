import java.util.Scanner;

class CopyString {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();

        String copy = "";
        for(char c : str.toCharArray())
            copy += c;

        System.out.println(copy);
        sc.close();
    }
}