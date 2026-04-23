import java.util.Scanner;

class SymmetricMatrix {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[][] a = new int[n][n];

        for(int i=0;i<n;i++)
            for(int j=0;j<n;j++)
                a[i][j] = sc.nextInt();

        boolean isSymmetric = true;

        for(int i=0;i<n;i++) {
            for(int j=0;j<n;j++) {
                if(a[i][j] != a[j][i]) {
                    isSymmetric = false;
                    break;
                }
            }
        }

        System.out.println(isSymmetric ? "Symmetric" : "Not Symmetric");

        sc.close();
    }
}