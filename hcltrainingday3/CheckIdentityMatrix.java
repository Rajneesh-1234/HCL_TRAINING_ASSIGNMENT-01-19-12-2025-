package hcltrainingassignment1.hcltrainingday3;

import java.util.Scanner;

public class CheckIdentityMatrix {

    static void isIdentity(int[][] a, int n) {
        boolean flag = true;

        for (int i = 0; i < n; i++)
            for (int j = 0; j < n; j++) {
                if (i == j && a[i][j] != 1)
                    flag = false;
                if (i != j && a[i][j] != 0)
                    flag = false;
            }

        System.out.println(flag ? "Identity Matrix" : "Not Identity Matrix");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        int[][] a = new int[n][n];

        for (int i = 0; i < n; i++)
            for (int j = 0; j < n; j++)
                a[i][j] = sc.nextInt();

        isIdentity(a, n);
    }
}
