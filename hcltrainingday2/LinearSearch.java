package hcltrainingassignment1.hcltrainingday2;

import java.util.Scanner;

public class LinearSearch {
    public static void linearSearch(int[]arr,int key){
        for(int i=0;i<arr.length;i++){
            if(arr[i]==key){
                System.out.println("Element found at index: "+i);
                return;
            }
        }
        System.out.println("Element not found");
    }
    public static void main(String[] args) {
        int []arr={1,2,3,4,5};
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a search element: ");
        int search=sc.nextInt();
        linearSearch(arr,search);
    }
}
