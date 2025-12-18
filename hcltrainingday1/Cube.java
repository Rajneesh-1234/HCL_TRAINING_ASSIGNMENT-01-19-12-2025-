package hcltrainingassignment1.hcltrainingday1;

public class Cube {
    public static double Cube(int a){
        double squre=Math.pow(a,3);
        return squre;
    }

    public static void main(String[] args) {
        System.out.println("Cube is :"+Cube(10));
    }
}
