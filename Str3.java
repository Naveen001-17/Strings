package Strings;

import java.util.Scanner;

public class Str3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the values");
        String str = sc.nextLine();
        char ch = sc.next().charAt(0);
        int count = 0 ;

        for(int i = 0 ; i<str.length(); i++)
        {
          char c = str.charAt(i);
          if(c==ch)
              count++;

        }
        System.out.println(ch+ " present " +count+ " times ");
    }
}
