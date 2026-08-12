package Lab;
import java.util.Scanner;
public class fibwhile{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter a number : ");
        int num=sc.nextInt();
        int a=0; 
        int b=1;
        System.out.println("Fibonacci series up to " +num+ ":");
        System.out.println(a+"\n"+b);
        int i=1;
        int c=a+b;
        while (i<num-1) {
            i++;
            System.out.println(c);
            a=b;
            b=c;
            c=a+b;
        }
        sc.close();
    }
}