package Lab;
import java.util.Scanner;
public class gcd {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter 1st number : ");
        int a=sc.nextInt();
        System.out.print("Enter 2nd number : ");
        int b=sc.nextInt();
        while (b!=0){
            int temp=b;
            b=a%b;
            a=temp; 
        }

        System.out.println("The gcd is "+a);
        sc.close();
    }
}
