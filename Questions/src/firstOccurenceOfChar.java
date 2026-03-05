public class firstOccurenceOfChar {
    public static void main(String[] args){
        String s="aeofe";
        char f='e';
        int n=s.length();
        int firstIndex=-1;
        for(int i=0;i<n;i++){
            if(s.charAt(i)==f){
                firstIndex=i;
                break;
            }
        }
        System.out.println(firstIndex);

        int lastIndex=-1;
        for(int i=0;i<n;i++){
            if(s.charAt(i)==f){
                lastIndex=i;
            }
        }
        System.out.print(lastIndex);

    }

}
