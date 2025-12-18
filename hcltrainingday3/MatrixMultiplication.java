package hcltrainingassignment1.hcltrainingday3;

import java.util.Scanner;

public class MatrixMultiplication {
        static void multiply(int[][] a, int[][] b, int r1, int c1, int c2) {
            int[][] res = new int[r1][c2];

            for (int i = 0; i < r1; i++)
                for (int j = 0; j < c2; j++)
                    for (int k = 0; k < c1; k++)
                        res[i][j] += a[i][k] * b[k][j];

            System.out.println("Multiplication Result:");
            print(res, r1, c2);
        }

        static void print(int[][] m, int r, int c) {
            for (int i = 0; i < r; i++) {
                for (int j = 0; j < c; j++)
                    System.out.print(m[i][j] + " ");
                System.out.println();
            }
        }

        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            int r1 = sc.nextInt();
            int c1 = sc.nextInt();
            int c2 = sc.nextInt();

            int[][] a = new int[r1][c1];
            int[][] b = new int[c1][c2];

            for (int i = 0; i < r1; i++)
                for (int j = 0; j < c1; j++)
                    a[i][j] = sc.nextInt();

            for (int i = 0; i < c1; i++)
                for (int j = 0; j < c2; j++)
                    b[i][j] = sc.nextInt();

            multiply(a, b, r1, c1, c2);
        }
}