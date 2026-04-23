//Swap two numbers without a temporary variable
public class SWITCHWITHOUTVAR {
    public static void main(String[] args) {
        int a = 3;
        int b = 2;
        a = a + b;
        b = a-b;
        a = a-b;
         System.out.println("AFTER SWAPPING " + "A:" +a + " B:" +b);

        
    }
    
}
