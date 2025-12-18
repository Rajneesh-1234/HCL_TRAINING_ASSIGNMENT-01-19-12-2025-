package hcltrainingassignment1.hcltrainingday2;

import java.util.Scanner;

public class BinarySearch {
    public  static void binarySearch(int[]arr,int key){
        int low=0,high=arr.length;
        while (low<=high){
            int mid=low+(high-low)/2;
            if(mid==key){
                System.out.println("Element found at index: "+mid);
                return;
            }
            else if(arr[mid]<=key){
                low=mid+1;
            }
            else {
                high=mid-1;
            }
        }
        System.out.println("Element not found");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] arr = {10, 20, 30, 40, 50};
        System.out.print("Enter element to search: ");
        int key = sc.nextInt();
        binarySearch(arr, key);
    }
}
