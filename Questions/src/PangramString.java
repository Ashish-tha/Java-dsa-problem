public class PangramString {
    public static void main(String[] args){
        String str="Wwe promptly judged antique ivory buckles for the next prize";
        int n=str.length();
        int [] freq=new int[26];
        for(int i=0;i<n;i++){
            char c=str.charAt(i);

            if(c>='a' && c<='z' || (c>='A' && c<='Z')){
                int idx=0;
                if(c>='a' && c<='z'){
                    idx=c-'a';
                }else{
                    idx=c-'A';
                }
                freq[idx]++;
            }

        }
        for(int i=0;i<freq.length;i++){
            if(freq[i]==0){
                System.out.println("not pangram");
                return;
            }
        }
        System.out.println("pangram");

    }
}
