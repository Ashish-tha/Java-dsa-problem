import java.util.HashMap;
import java.util.LinkedHashMap;

public class printCharFreqUsingHashMap {
    public static void main(String[] args){
        String str="aaabbccd";
        HashMap<Character,Integer> freMap=new LinkedHashMap<>();
        int n= str.length();
        for(int i=0;i<n;i++){
            char ch=str.charAt(i);
            freMap.put(ch, freMap.getOrDefault(ch,0)+1);
        }
        for(char ch:freMap.keySet()){
            System.out.print(ch+""+ freMap.get(ch));
        }
    }
}
