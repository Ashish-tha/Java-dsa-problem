public class FindAllSubArray {
    public static void main(String[] args){
        int arr []={1,2,3,4,5};
        int n=arr.length;
        //int sum=0;
       for(int i=0;i<n;i++){
           int sum=0;
           String ans="";
           for(int j=i;j<n;j++){
//
//               for(int k=i;k<=j;k++){
//                   System.out.print(arr[k]+" ");
////                   sum+=arr[k];
//               }
               ans+=arr[j];
               System.out.println(ans);

//               System.out.println();
           }
       }
        System.out.println();
    }
}
