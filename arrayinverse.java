public class Arrayinverse {
public static void main(String [] args){
    int a[][]={{1,2,3},
                {4,5,6},
                {7,8,9}};
    int b[][]={{0,0,0},
                {0,0,0},
                {0,0,0}};
    //int c[][]=new int[3][3];
    for(int i=0;i<a.length;i++){
        for(int j=0;j<a[0].length;j++){

            b[i][j]=a[j][i];
            System.out.print(b[i][j]+" ");
        }
        System.out.println();
    }
}
}