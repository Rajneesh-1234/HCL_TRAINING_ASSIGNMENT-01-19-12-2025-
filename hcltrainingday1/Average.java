package hcltrainingassignment1.hcltrainingday1;

public class Average {
    public static double average(int ...args){
        double avg=0;
        int sum=0;
        for(int i=0;i<args.length;i++){
            sum+=args[i];
        }
        avg= sum/args.length;
        return avg;
    }

    public static void main(String[] args) {
        System.out.println("Average is : "+average(10,20,30));
    }
}
