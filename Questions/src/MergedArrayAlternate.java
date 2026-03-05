public class MergedArrayAlternate {
    public static void main(String[] args){
        int [] arr={1,2,3};
        int [] arr1={4,5,6,7,8};
        int n=arr.length;
        int m=arr1.length;

        int merged[]=new int[n+m];

        int i=0,j=0,k=0;
        while(i<n && j<m){
            merged[k++]=arr[i++];
            merged[k++]=arr1[j++];
        }
        while (i<n){
            merged[k++]=arr[i++];
        }
        while (j<m){
            merged[k++]=arr1[j++];
        }

        for(int num:merged){
            System.out.print(num+ " ");
        }
    }
}
