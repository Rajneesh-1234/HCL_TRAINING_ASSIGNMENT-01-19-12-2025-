package hcltrainingassignment1.hcltrainingday3;

import java.util.Scanner;

public class Fibonacci {
    public static void fibonacci(int num){
        int a=0,b=1;
        System.out.println("Fibonacci: ");
        for(int i=1;i<=num;i++){
            System.out.print(a+" ");
            int c=a+b;
            a=b;
            b=c;
        }
        System.out.println();
    }

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a number: ");
        int x=sc.nextInt();
       fibonacci(x);
    }
}
