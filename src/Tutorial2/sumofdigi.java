package Tutorial2;
import java.util.Scanner;
public class sumofdigi {
    public static void main(String[] args) {
        int t,sum=0;
        Scanner sc=new Scanner(System.in);
        System.out.println("enter a number:");
        int num=sc.nextInt();
        t=num;
        while(num!=0){
            sum+=(num%10);
            num=num/10;
        }
        System.out.println("Sum of digits of "+t+" is "+sum);
        sc.close();
    }
}
