package hcltrainingassignment1.hcltrainingday1;

public class Fibonacci {
    public static void fibonacci(int num){
        int a=0,b=1;
        System.out.println("Fibonacci: ");
        for(int i=1;i<=num;i++){
            System.out.print(a+" ");
            int c=a+b;
            a=b;
            b=c;
        }
        System.out.println();
    }

    public static void main(String[] args) {
       fibonacci(10);
    }
}
