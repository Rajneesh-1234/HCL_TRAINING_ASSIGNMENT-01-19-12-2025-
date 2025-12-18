package hcltrainingassignment1.hcltrainingday4;
import java.util.Scanner;
public class TwoDArrayEx1 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a size of row and cols: ");
        int n=sc.nextInt();
        int m=sc.nextInt();
        int[][]arr=new int[n][m];
        System.out.println("Enter an elements of "+n+ " rows and "+m+" cols: ");
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                arr[i][j]=sc.nextInt();
            }
        }
        int sum=0;
        double avg=0;
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                sum=sum+arr[i][j];
            }
        }
        avg=sum/arr.length;
        System.out.println("Total sum is: "+sum);
        System.out.println("Average of the 2D array is : "+avg);
    }
}
