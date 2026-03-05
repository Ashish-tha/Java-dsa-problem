public class CharFreqUsingArray {
    public static void main(String[] args){
        String s="aabccc";
        int n=s.length();
        int [] freq=new int[26];
        for(int i=0;i<n;i++){
            int idx=s.charAt(i)-'a';
            freq[idx]++;
        }

        for(int i=0;i<freq.length;i++) {
            //if(freq[i]>0){
                char ch=(char) (i+'a');
                System.out.println("freq of " + ch+ " is " +freq[i]);
           // }
            //System.out.println(freq[i]);

        }
    }
}
