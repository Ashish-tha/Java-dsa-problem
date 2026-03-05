public class hund_fife {
    public static void main(String[] args) {
        //            else {
        //                System.out.println(i);
        //            }
        for (int i = 100; i <= 500; i++)
            if (i % 5 == 0 && i % 11 == 0) {
                System.out.println(i + " → cool dude");
            } else if (i % 5 == 0) {
                System.out.println(i + " → cool");
            } else if (i % 11 == 0) {
                System.out.println(i + " → dude");
            }
    }
}
