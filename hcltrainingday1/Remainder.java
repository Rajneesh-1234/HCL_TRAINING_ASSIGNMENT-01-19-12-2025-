package hcltrainingassignment1.hcltrainingday1;

public class Remainder {
    public static int Remainder(int a, int b){
        int remainder=a%b;
        return remainder;
    }

    public static void main(String[] args) {
        System.out.println("Remainder is :"+Remainder(10,2));
    }
}
