package hcltrainingassignment1.hcltrainingday2;

import java.util.Arrays;
import java.util.Scanner;

public class Deletion {
    public static void deleteElement(int[]arr,int delete){
        System.out.println("After Deletion:");
        for(int x:arr){
            if(delete==x)
                continue;
            System.out.println(x);
        }
    }

    public static void main(String[] args) {
        int[]arr={1,2,3,4,5};
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a deleting element: ");
        int delEle=sc.nextInt();
        System.out.println("Before Deletion:");
        System.out.println(Arrays.toString(arr));
        deleteElement(arr,delEle);
    }
}
