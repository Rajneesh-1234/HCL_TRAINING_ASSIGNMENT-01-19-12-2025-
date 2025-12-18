package hcltrainingassignment1.hcltrainingday3;

import java.util.Scanner;

public class Prime {
    public static boolean isPrime(int num){
        if(num<=1){
            return false;
        }
        for(int i=2;i<=num/2;i++){
            if(num%i==0){
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a number: ");
        int num=sc.nextInt();
        System.out.println("Is "+num+" a prime number? "+isPrime(num));
    }
}

