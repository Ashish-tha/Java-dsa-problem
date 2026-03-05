public class Fibonacci {
    public static void main(String[] args){
        int n=5;
        int a=0;
        int b=1;
//        int sum=0;
        for(int i=1;i<=n;i++){
            System.out.println(a);
            int c=a+b;
//            sum+=a;
            a=b;
            b=c;

        }
//        System.out.println("Sum of fibonacci term "+ sum);

    }

}
