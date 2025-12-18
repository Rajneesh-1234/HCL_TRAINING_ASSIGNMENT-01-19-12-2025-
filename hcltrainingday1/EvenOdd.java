package hcltrainingassignment1.hcltrainingday1;

public class EvenOdd {
    public static String evenodd(int a){
        return a%2==0?"Even Number":"Odd Number";
    }

    public static void main(String[] args) {
        System.out.println("This is the : "+evenodd(10));
    }
}
