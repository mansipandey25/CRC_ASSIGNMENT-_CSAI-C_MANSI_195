import java.util.Scanner;

class RemoveNonAlphabet {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();

        String result = "";

        for(char ch : str.toCharArray())
            if(Character.isLetter(ch))
                result += ch;

        System.out.println(result);
        sc.close();
    }
}