import java.util.Scanner;

public class LeapYear {
    public static void main (String[] args){
        System.out.print("Enter year");
        Scanner sc=new Scanner(System.in);
        int year=sc.nextInt();

        if(year%400==0 || (year%4==0 && year%100!=0)){
            System.out.print(year+ "leap year");
        }else{
            System.out.print(year+ "not leap year");
        }
    }
}
