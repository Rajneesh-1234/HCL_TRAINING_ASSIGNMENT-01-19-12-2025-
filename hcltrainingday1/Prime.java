package hcltrainingassignment1.hcltrainingday1;

public class Prime {
    public static boolean prime(int n){
        if(n<=1){
            return false;
        }
        for(int i=2;i<=n/2;i++){
            if(n%i==0){
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        System.out.println("Is this prime number : "+prime(7));
    }
}
