//Brute force.... o(n2)

//public class TwoSum {
//    public static void main(String[] args){
//        int arr[]={1,2,3,4};
//        int n=arr.length;
//        int target=8;
//
//        for(int i=0;i<n;i++){
//
//            for(int j=i+1;j<n;j++){
//                if(arr[i]+arr[j]==target){
//                    System.out.println("index of i is "+ i+ "index of j is "+ j);
//                    return;
//                }
//            }
//        }
//        System.out.println("pair not found");
//    }
//}


import java.util.HashMap;

/// Optimized Way Hashmap O(n)


public class TwoSum {
    public static void main(String [] args){
        int arr []={1,2,3,4,5};
        int target=50;
        int n=arr.length;

        HashMap<Integer,Integer> targetMap=new HashMap<>();
        for(int i=0;i<n;i++){
            int need=target-arr[i];

            if(targetMap.containsKey(need)){
                System.out.println("index of first "+ targetMap.get(need)+" index of second "+ i);
                return;
            }
            targetMap.put(arr[i],i);
        }

        System.out.println("no pair found");

    }
}
