package Lab;
import java.util.Scanner;
public class numrev {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter a number : ");
        int num=sc.nextInt();
        int rev=0;
        for (int i=num;i!=0;i/=10){
            rev=(rev*10)+i%10;
        }
        System.out.println("The reverse of "+num+" is: "+rev);
        sc.close();
    }
}
