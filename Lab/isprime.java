package Lab;
import java.util.Scanner;
public class isprime {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter a number : ");
        int num=sc.nextInt();
        boolean f=true;
        if (num<=1){
            f=false;
        }
        else{
            for (int i=2;i<=num/2;i++) {
                if (num%i==0) {
                    f=false;
                    break;
                }
            }
        }
        if (f) {
            System.out.println(num+" is a prime number");
        } 
        else{
            System.out.println(num+" is not a prime number");
        }
        sc.close();
    }
}
