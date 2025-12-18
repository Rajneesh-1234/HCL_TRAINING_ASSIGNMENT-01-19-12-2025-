package hcltrainingassignment1.hcltrainingday2;

public class Insertion {
    public static void insertElement(int[]arr){
        int[]element=new int[arr.length];
        for(int i=0;i<arr.length;i++){
            element[i]=arr[i];
        }
        System.out.println("After Insertion:");
        for(int x:element){
            System.out.println(x);
        }
    }

    public static void main(String[] args) {
        int[]arr={1,2,3,4,5};
        insertElement(arr);
    }
}
