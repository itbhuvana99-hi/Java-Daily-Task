import java.util.Scanner;
public class Matrixsub{
    public static void main(String [] args){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter A matrix : ");
        int a[][]=new int[2][3];
        for(int i=0;i<a.length;i++){
            for(int j=0;j<a[0].length;j++){
                a[i][j]=sc.nextInt();

            }
            // System.out.println();

        }
        System.out.println("Enter B matrix : ");
        int b[][]=new int[2][3];
        for(int i=0;i<b.length;i++){
            for(int j=0;j<b[0].length;j++){
                b[i][j]=sc.nextInt();

            }
             //System.out.println();

        }
        int c[][]=new int[2][3];
        for(int i=0;i<a.length;i++){
            for(int j=0;j<a[0].length;j++){
                c[i][j]=a[i][j]/b[i][j];
                System.out.print(c[i][j]+" ");
            }
            System.out.println();
        }
    }
}