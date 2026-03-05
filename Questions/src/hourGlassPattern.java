public class hourGlassPattern {
    public static void main(String[] args){
        int n=5;
        for(int i=1;i<=5;i++){
            for(int j=1;j<=(i-1);j++){
                System.out.print(" ");
            }
            for(int j=1;j<=(n-i+1);j++){
                System.out.print(" *");
            }
            System.out.println();
        }
        for(int i=2;i<=n;i++){
            for(int j=1;j<=(n-i);j++){
                System.out.print(" ");
            }
            for(int j=1;j<=(i);j++){
                System.out.print(" *");
            }
            System.out.println();

// Diamond Pattern........
//        for(int i=1;i<=n;i++){
//            for(int j=1;j<=(n-i);j++){
//                System.out.print(" ");
//            }
//            for(int j=1;j<=(i);j++){
//                System.out.print(" *");
//            }
//            System.out.println();
        }
    }
}
