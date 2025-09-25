package Strings;

import java.util.Scanner;

public class Str1 {
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        System.out.println("Enter the names");
        String str = sc.nextLine();
        int uc=0, lc= 0;
        for(int i= 0 ; i<str.length(); i++)
        {
            char ch = str.charAt(i);
            {
                if (ch >= 'A' && ch <= 'Z')
                    uc++;
                else if (ch >= 'a' && ch <= 'z')
                    lc++;
            }
        }
        System.out.println("Number of capital letter"+uc);
        System.out.println("Numebr of small lettre"+lc);
    }
}
