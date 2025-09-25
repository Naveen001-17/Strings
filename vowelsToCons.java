package Strings;

public class vowelsToCons {
    static String vowelsCapConsSmall(String str)
    {
        char[] ch =str.toCharArray();
        for(int i=0 ; i< ch.length; i++)
        {
            if (ch[i]>='A'&&ch[i]<='Z')
            {
                if (ch[i]!='A'&&ch[i]!='E'&& ch[i]!='I' && ch[i]!='O' && ch[i]!='U')
                    ch[i]=(char) (ch[i]+32);
            } else if (ch[i]>='a' && ch[i]<='z') {
                if (ch[i]=='a'|| ch[i]=='e' || ch[i]=='i' || ch[i]=='o' || ch[i]=='u')
                    ch[i]=(char) (ch[i]-32);

            }
        }
        return new String(ch);
    }

    public static void main(String[] args) {
        System.out.println(vowelsCapConsSmall("Naveen"));
    }
}
