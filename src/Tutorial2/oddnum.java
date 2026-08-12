package Tutorial2;
import java.util.Scanner;
public class oddnum {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a number:");
        int num=sc.nextInt();
        System.out.println("Odd numbers till "+num+" are:\n");
        for (int i=1;i<=num;i++){
            if(i%2!=0){
                System.out.println(i+"\t");
            }
        }
        sc.close();
    }
}
