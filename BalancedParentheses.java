import java.util.Scanner;
import java.util.Stack;

class BalancedParentheses {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();

        Stack<Character> stack = new Stack<>();
        boolean valid = true;

        for(char ch : str.toCharArray()) {
            if(ch=='(' || ch=='{' || ch=='[')
                stack.push(ch);
            else if(ch==')' || ch=='}' || ch==']') {
                if(stack.isEmpty()) {
                    valid = false;
                    break;
                }
                char top = stack.pop();
                if((ch==')' && top!='(') ||
                   (ch=='}' && top!='{') ||
                   (ch==']' && top!='[')) {
                    valid = false;
                    break;
                }
            }
        }

        if(!stack.isEmpty()) valid = false;

        System.out.println(valid ? "Balanced" : "Not Balanced");
        sc.close();
    }
}