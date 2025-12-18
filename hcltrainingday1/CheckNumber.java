package hcltrainingassignment1.hcltrainingday1;

public class CheckNumber {
    public static String checkNumber(int num){
        if(num<0){
            return "Negative Number";
        }
        else if(num>0){
            return "Positive Number";
        }
        else {
            return "Zero Number";
        }
    }

    public static void main(String[] args) {
        System.out.println("Number is : "+checkNumber(5));
    }
}
