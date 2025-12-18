package hcltrainingassignment1.hcltrainingday4;

import java.util.Scanner;

public class ArrayEx1 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a size of array: ");
        int n=sc.nextInt();
        System.out.println("Enter an "+n+" elements: ");
        int []arr=new int[n];
        for(int i=0;i<arr.length;i++){
            arr[i]=sc.nextInt();
        }
        int max=Integer.MIN_VALUE;
        for(int x:arr){
            if(x>max){
                max=x;
            }
        }
        System.out.println("Maximum Element is: "+max);
    }
}
