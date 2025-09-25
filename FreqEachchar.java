package Strings;

public class FreqEachchar {
    public static void main(String[] args) {
    String st = "ammaappa";
    int[] ct= new int[128];
    for(int i=0; i<st.length(); i++){
        char ch= st.charAt(i);
        ct[ch]++;

    }
    for(int i=0; i<ct.length; i++){
        if (ct[i] == 0){

        if(ct[i]!=0)
            System.out.println((char)i+"----->"+ct[i]);
    }}

}
}