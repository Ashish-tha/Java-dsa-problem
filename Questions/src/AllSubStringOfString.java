public class AllSubStringOfString {
    public static void main(String[] args){
        String str="abcd";
        int n=str.length();
        for(int i=0;i<n;i++){
            String ans="";
            for(int j=i;j<n;j++){
                ans=ans+str.charAt(j);
                System.out.println(ans);
            }
        }
    }
}
