package Tutorial3;
import java.util.Scanner;
public class oddevencount {
    public static void main(String[] args){
        int oc=0,ec=0;
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter no. of elements :");
        int n=sc.nextInt();
        int[] arr =new int[n];
        System.out.println("Enter "+n+" numbers:");
        for (int i=0;i<n;i++) {
            arr[i]=sc.nextInt();
        }
        for (int i=0;i<n;i++) {
            if(arr[i]%2==0){
                ec+=1;
            }
            else{
                oc+=1;
            }
        }
        System.out.println("No. of even numbers : "+ec);
        System.out.println("No. of odd number: "+oc);
        sc.close();
    }}