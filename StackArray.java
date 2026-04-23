import java.util.Scanner;

class StackArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int size = sc.nextInt();
        int[] stack = new int[size];
        int top = -1;

        int choice;
        do {
            choice = sc.nextInt();

            switch(choice) {
                case 1:
                    int val = sc.nextInt();
                    if(top == size-1)
                        System.out.println("Overflow");
                    else
                        stack[++top] = val;
                    break;

                case 2:
                    if(top == -1)
                        System.out.println("Underflow");
                    else
                        System.out.println("Popped: " + stack[top--]);
                    break;

                case 3:
                    for(int i=top;i>=0;i--)
                        System.out.print(stack[i]+" ");
                    System.out.println();
                    break;
            }
        } while(choice != 4);

        sc.close();
    }
}