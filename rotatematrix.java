
public class Main {
    public static void main(String[] args) {

        int a[][] = {
            {1,2,3},
            {4,5,6},
            {7,8,9}
        };

        int b[][] = new int[3][3];
        int n = a.length;

        
        for(int i=0; i<n; i++) {
            for(int j=0; j<n; j++) {
                b[j][n-1-i] = a[i][j];
            }
        }
        System.out.println("Rotated Matrix:");

        for(int i=0; i<n; i++) {
            for(int j=0; j<n; j++) {

                System.out.print(b[i][j] + " ");

            }
            System.out.println();
        }
    }
}
