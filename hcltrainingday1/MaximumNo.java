package hcltrainingassignment1.hcltrainingday1;

public class MaximumNo {
    public static int finMaximum(int ...args){
        int max=0;
        for(int i=0;i<args.length;i++){
            if(args[i]>max){
                max=args[i];
            }
        }
        return max;
    }

    public static void main(String[] args) {
        System.out.println("Maximum number is : "+finMaximum(2,3,6,7,10,4));
    }
}
