package hcltrainingassignment1.hcltrainingday3;

import java.util.Scanner;

public class Armstrong {
    public static boolean isArmstrong(int num){
            int copy=num,sum=0;
            while (num>0){
                int rem=num%10;
                sum= (int) (sum+Math.pow(rem,3));
                num=num/10;
            }
            return copy==sum;
    }

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a number:");
        int num=sc.nextInt();
        System.out.println("Is "+ num+ " Armstrong Number : "+isArmstrong(num));
    }
}
