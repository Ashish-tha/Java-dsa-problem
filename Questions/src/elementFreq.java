import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.TreeMap;

public class elementFreq {
    public static void main(String[] args){
        int [] arr={1,1,1,3,4,5};
        int n=arr.length;
        HashMap<Integer,Integer> freqMap=new HashMap<>();
        for(int i=0;i<n;i++){
            int key=arr[i];
            freqMap.put(key,freqMap.getOrDefault(key,0)+1);
        }
        for(int key:freqMap.keySet()){
            System.out.println("freq of "+ key+ " is " +freqMap.get(key));
        }

    }
}
