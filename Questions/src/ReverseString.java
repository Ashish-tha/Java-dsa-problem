public class ReverseString {
    public static void main(String[] args){
        String str="ashish";
        String revString="";
        int n=str.length();

        for(int i=n-1;i>=0;i--){
            revString+=str.charAt(i);
        }
        System.out.println(revString);

    }
}
