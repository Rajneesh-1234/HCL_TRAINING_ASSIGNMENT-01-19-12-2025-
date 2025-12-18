package hcltrainingassignment1.hcltrainingday2;

public class EvenOddCount {
    public static void evenOddCount(int[]arr){
        int even=0;
        int odd=0;
        for(int x: arr){
            if(x%2==0){
                even++;
            }else{
                odd++;
            }
        }
        System.out.println("Total Even number count: "+even);
        System.out.println("Total Odd number count: "+odd);
    }

    public static void main(String[] args) {
        int[]arr={10,15,20,25,30};
        evenOddCount(arr);
    }
}
