package hcltrainingassignment1.hcltrainingday2;

public class MaximumElement {
    public static int findMaximumElement(int[]arr){
        int max=Integer.MIN_VALUE;
        for(int x:arr){
            if(x>max){
                max=x;
            }
        }
        return max;
    }

    public static void main(String[] args) {
        int[]arr={10,22,45,34,67};
        System.out.println("Find Maximum Element is: "+findMaximumElement(arr));
    }
}
