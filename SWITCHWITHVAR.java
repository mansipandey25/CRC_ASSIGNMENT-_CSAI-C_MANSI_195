public class SWITCHWITHVAR{
    public static void main(String[] args) {
        int a = 2;
        int b = 3;
        int temp;
        temp = a;
        a = b;
        b = temp;
        System.out.println("AFTER SWAPPING " + "A:" +a + " B:" +b);
    }
    
}
