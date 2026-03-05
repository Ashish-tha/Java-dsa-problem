public class SecondLrgMin {
    public static void main(String[] args){
        int [] arr={1,2,3,4,5};
        int largest=Integer.MIN_VALUE;
        int n=arr.length;
        for(int i=0;i<n;i++){
            if(arr[i]>largest){
                largest=arr[i];
            }
        }

        int secondlarg=Integer.MIN_VALUE;
        for(int i=0;i<n;i++){
            if(arr[i]>secondlarg && arr[i]!=largest){
                secondlarg=arr[i];
            }
        }
        System.out.println("Second large no"+ " "+ secondlarg);

        int min=Integer.MAX_VALUE;
        for(int i=0;i<n;i++){
            if(arr[i]<min){
                min=arr[i];
            }
        }
        int sMin=Integer.MAX_VALUE;
        for (int i=0;i<n;i++){
            if(arr[i]<sMin && arr[i]!=min){
                sMin=arr[i];
            }
        }
        System.out.println("Second Min no"+ " "+ sMin);
    }

}
