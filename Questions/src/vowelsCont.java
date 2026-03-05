public class vowelsCont {
    public static void main(String[] args){
        String str="abecisoxu";
        int n=str.length();
        int vowel=0;
        int cons=0;
        for(int i=0;i<n;i++) {
            char c = str.charAt(i);
            if(c=='a'|| c=='e'|| c=='i'||c=='o'||c=='u'){
                vowel++;
            }else{
                cons++;
            }
        }
        System.out.println(vowel+ "vowles count");
        System.out.println(cons+ "cons count");
    }
}
