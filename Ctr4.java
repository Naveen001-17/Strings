package Strings;

import java.util.Scanner;

public class Ctr4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the value");
        String str = sc.nextLine();
        char ch= sc.next().charAt(0);
//        for(int i=0 ; i<str.length(); i++)
        {
            if(str.indexOf(ch)!=-1)
                System.out.println("Present"+ch);
            else
                System.out.println("Not Present " +ch);
        }


sc.close();

    }
}
