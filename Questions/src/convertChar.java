public class convertChar {
    public static void main(String[] args){
        String str="abcX22YZ11";
        int n=str.length();
        for(int i=0;i<n;i++){
            char ch=str.charAt(i);
            if(ch>='a' && ch<='z'){
                System.out.print((char) (ch-32));
            } else if (ch>='A' && ch<='Z') {
                System.out.print((char) (ch+32));
            }else{
                System.out.print(ch);
            }
        }
    }
}
