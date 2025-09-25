package Strings;

public class Upperlowes {

    public static void main(String[] args) {
        System.out.println(toCapital("Ramesh"));
        String str = "Ramesh";
        String cs = str.toUpperCase();
        String ch = toCapital(str);
    }

     static String toCapital(String str) {
         char[] ch = str.toCharArray();
         for (int i = 0; i < ch.length; i++) {
             if (ch[i] >= 'a' && ch[i] <= 'z') {
                 ch[i] = (char) (ch[i] - 32);
             }
         }
         return new String(ch);

     }


}

