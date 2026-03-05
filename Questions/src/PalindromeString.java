public class PalindromeString {
    public static void main(String[] args){
        String str="medemm";
        int i=0;
        int j=str.length()-1;
        int count=0;

        while(i<j){
            if(str.charAt(i)!=str.charAt(j)){
                count++;
                break;
            }
            i++;
            j--;
        }
        if(count==0) System.out.println("Palindrome");
        else System.out.println("Not Palindrome");
    }
}