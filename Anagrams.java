package Strings;

import java.util.Arrays;
import java.util.Scanner;

public class Anagrams {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the names");
        String str1 =sc.nextLine();
        System.out.println("Enter the second number");
        String str2=sc.nextLine();
        if(isAnagrams(str1,str2)){
            System.out.println("the string are anagrams");

        }
        else{
            System.out.println("the string is not anagrams");
        }
        sc.close();

    }

    public static boolean isAnagrams(String s1 , String s2){
        s1 = s1.replaceAll("\\s", "").toLowerCase();
        s2 = s2.replaceAll("\\s", "").toLowerCase();
        if (s1.length() != s2.length()) {
            return false;
        }
        char[] arr1 = s1.toCharArray();
        char[] arr2 = s2.toCharArray();

        Arrays.sort(arr1);
        Arrays.sort(arr2);


        return Arrays.equals(arr1, arr2);
    }

}
