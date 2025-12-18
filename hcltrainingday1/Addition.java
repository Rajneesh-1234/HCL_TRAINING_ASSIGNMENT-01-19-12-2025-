package hcltrainingassignment1.hcltrainingday1;

public class Addition {
    public static int addition(int ...varargs){
        int sum=0;
        for(int i=0;i<varargs.length;i++){
            sum+=varargs[i];
        }
        return sum;
    }

    public static void main(String[] args) {
        System.out.println("Sum is :"+addition(10,20));
        System.out.println("Sum is :"+addition(10,20,30,40,50));

    }
}
