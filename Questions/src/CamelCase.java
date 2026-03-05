public class CamelCase {
    public static void main(String[] args){
        String s="abb_cd_abbc";
        int n=s.length();
       // String ans="";
        for(int i=0;i<n;i++){
            char c=s.charAt(i);
            //ans=ans+c;
            if(c=='_'){
               char a=s.charAt(i+1);
               System.out.print((char) (a-32));
               i++;
            }else{
                System.out.print(c);
            }
        }
    }
}
