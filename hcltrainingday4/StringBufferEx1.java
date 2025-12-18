package hcltrainingassignment1.hcltrainingday4;

import java.util.Scanner;
public class StringBufferEx1 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        StringBuffer sb=new StringBuffer();
        sb.append(sc.nextLine());
        System.out.println("Capacity of the StringBuffer : "+sb.capacity());
        System.out.println("Length of the StringBuffer: "+sb.length());
        System.out.println("Append new String of the StringBuffer: "+sb.append("Bhopal"));
        System.out.println("Insert new String of the StringBuffer: "+sb.insert(2,"JAVA"));
        System.out.println("Reverse of the StringBuffer: "+sb.reverse());
        System.out.println("Delete one character of the StringBuffer: "+sb.deleteCharAt(0));
        System.out.println("Delete String of the String: "+sb.delete(0,5));
    }
}
