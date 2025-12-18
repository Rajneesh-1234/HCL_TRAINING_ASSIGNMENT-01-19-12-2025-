package hcltrainingassignment1.hcltrainingday3;

import java.util.Scanner;

public class MatrixSubstraction {
    public static void subtractMatrices(int[][]arr,int[][]brr,int r,int c){
       int[][]result=new int[r][c];
       for(int i=0;i<r;i++){
           for(int j=0;j<c;j++){
               result[i][j]=arr[i][j]-brr[i][j];
           }
       }

       for (int i=0;i<r;i++){
           for(int j=0;j<c;j++){
               System.out.print(result[i][j]);
           }
           System.out.println();
       }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int r = sc.nextInt();
        int c = sc.nextInt();

        int[][] a = new int[r][c];
        int[][] b = new int[r][c];

        for (int i = 0; i < r; i++)
            for (int j = 0; j < c; j++)
                a[i][j] = sc.nextInt();

        for (int i = 0; i < r; i++)
            for (int j = 0; j < c; j++)
                b[i][j] = sc.nextInt();

        subtractMatrices(a, b, r, c);
    }
}
