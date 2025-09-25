package Strings;

import java.util.Scanner;

public class Str2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the values");
        String str = sc.nextLine();
        int  alpa = 0 , digit = 0, special = 0 ;

        for (int i = 0 ; i<str.length(); i++)
        {
            char cc = str.charAt(i);
            if(cc >='A' && cc <= 'Z' || cc>='a' && cc<='z')
                alpa++;
            else if(cc >= '0' && cc<='9')
                digit++;

            else
                special++;
        }
        System.out.println("number of alpabets " + alpa);
        System.out.println("number of digits " + digit);
        System.out.println("number of special character " + special);
    }
}
