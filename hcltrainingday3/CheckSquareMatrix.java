package hcltrainingassignment1.hcltrainingday3;

import java.util.Scanner;

public class CheckSquareMatrix {

    static void isSquare(int r, int c) {
        if (r == c)
            System.out.println("Matrix is Square");
        else
            System.out.println("Matrix is NOT Square");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int r = sc.nextInt();
        int c = sc.nextInt();
        isSquare(r, c);
    }
}
