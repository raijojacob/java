package Tutorial2;
import java.util.Scanner;
public class palincheck {
    public static void main(String[] args){
        int r=0,n=0;
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a number :");
        int num=sc.nextInt();
        n=num;
        while(num!=0){
            r=(r*10)+(num%10);
            num=num/10;
        }

        if (n==r){
            System.out.println("Number is a palindrome");
        }
        else{
            System.out.println("Number is not a palindrome");
        }
        sc.close();
    }
}
