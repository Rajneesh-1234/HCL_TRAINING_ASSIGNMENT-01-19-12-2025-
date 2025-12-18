package hcltrainingassignment1.hcltrainingday1;

public class SumOfDigits {
    public static int sumOfDigit(int num){
        int sum=0;
        while (num>0){
            int rem=num%10;
            sum=sum+rem;
            num=num/10;
        }
        return sum;
    }

    public static void main(String[] args) {
        System.out.println("Sum Of Digit is : "+sumOfDigit(67676));
    }
}
