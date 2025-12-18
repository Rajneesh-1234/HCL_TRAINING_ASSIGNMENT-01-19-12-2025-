package hcltrainingassignment1.hcltrainingday3;

import java.util.Scanner;

public class Palindrome {
    public static boolean isPalindrome(int num){
        int copy=num;
        int rev=0;
        while (num>0){
            int rem=num%10;
            rev=rev*10+rem;
            num=num/10;
        }
        return rev==copy;
    }

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a number: ");
        int num=sc.nextInt();
        System.out.println("Is "+num+" a Palindrome Number?: "+isPalindrome(num));
    }
}
