public class commonLetter {
    public static void main(String[] args){
        String s1="abc";
        String s2="xyz";
       int n= s1.length();
       int m=s2.length();

      boolean found=false;
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(s1.charAt(i)==s2.charAt(j)){
                    found=true;
                    break;
                }
            }
            if(found) break;
        }
        if(found){
            System.out.print("common letters");
        }else{
            System.out.print("not common letters");
        }
    }

}
