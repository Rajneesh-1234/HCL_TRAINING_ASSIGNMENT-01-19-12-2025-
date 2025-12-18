package hcltrainingassignment1.hcltrainingday4;

import java.util.Scanner;

public class StringEx1 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a String: ");
        String s1=sc.nextLine();
        System.out.println("Length of the String: "+s1.length());
        System.out.println("Convert lower case of the String: "+s1.toLowerCase());
        System.out.println("Convert UpperCase of the String : "+s1.toUpperCase());
        System.out.println("Find characters of the String : "+s1.charAt(0));
        System.out.println("Enter a String for comparison: ");
        String s2=sc.nextLine();
        System.out.println("Are two String Same? "+s1.equals(s2));
        System.out.println("Are two String Same? "+s1.equalsIgnoreCase(s2));
        System.out.println("Is Matching starting data of the string?"+s1.startsWith(s2));
        System.out.println("Is Matching ending data of the string?"+s1.endsWith(s2));
        System.out.println("Find the  matching elements of a index: "+s1.indexOf(s2));
        System.out.println("Find the matching elements of the string from ending position index: "+s1.lastIndexOf(s2));
        System.out.println("Find substring of the String : "+s1.substring(0,4));
        System.out.println("Concatenation of the String : "+s1.concat(s2));
        System.out.println("Trim of the String : "+s1.trim());
    }
}
