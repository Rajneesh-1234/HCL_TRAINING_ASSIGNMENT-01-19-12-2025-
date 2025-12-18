package hcltrainingassignment1.hcltrainingday1;

public class Perfect {
    public static boolean isPerfect(int num){
            int sum=0,copy=num;
            for(int i=1;i<=num/2;i++){
                if(num%i==0){
                    sum+=i;
                }
            }
            return sum==copy;
    }

    public static void main(String[] args) {
        System.out.println("Is this Perfect Number : "+isPerfect(6));
    }
}
