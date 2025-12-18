package hcltrainingassignment1.hcltrainingday1;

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
        System.out.println("Is this Armstrong Number : "+isArmstrong(153));
    }
}
