package Lab;
import java.util.Scanner;
public class fact {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter a number : ");
        int n=sc.nextInt();
        long fact=1;
        int c=n; 
        
        while (c>0) {
            fact=fact*c; 
            c--;
        }
        
        System.out.println("The factorial of "+n+" is: "+fact);
        sc.close();
    }
    }
