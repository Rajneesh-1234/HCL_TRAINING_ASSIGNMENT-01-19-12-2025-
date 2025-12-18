package hcltrainingassignment1.hcltrainingday2;

import java.util.Arrays;

public class InsertionSort {
    public static void insertionSort(int []arr){
        int i,j,temp;
        for(i=0;i<arr.length-1;i++){
            for(j=i+1;j>0;j--){
                if(arr[j]<arr[j-1]){
                    temp=arr[j];
                    arr[j]=arr[j-1];
                    arr[j-1]=temp;
                }else {
                    break;
                }
            }
        }
    }

    public static void main(String[] args) {
        int[]arr={5,2,11,9,6,8,4};
        System.out.println("Before Sorting: ");
        System.out.println(Arrays.toString(arr));
        insertionSort(arr);
        System.out.println("Before Sorting: ");
        System.out.println(Arrays.toString(arr));
    }
}
