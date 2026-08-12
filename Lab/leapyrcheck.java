package Lab;
import java.util.Scanner;
public class leapyrcheck {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter a year: ");
        int yr=sc.nextInt();
        boolean flg;

        if ((yr%4==0&&yr%100!=0) || (yr%400==0)){
            flg=true;
        }else{
            flg=false;
        }

        if (flg) {
            System.out.println(yr+" is a leap year");
        }else{
            System.out.println(yr+" is not a leap year");
        }
        sc.close();
    }
}

