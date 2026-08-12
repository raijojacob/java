package Tutorial3;

import java.util.Scanner;

public class sumavg {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the number of elements: ");
        int n=sc.nextInt();
        int[] arr=new int[n];
        System.out.println("Enter "+n+" numbers:");
        for (int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        int sum=0;
        float avg=0;
        for (int i=0;i<n;i++){
            sum+=arr[i];
        }
        avg=(float) sum/n;
        System.out.println("Sum of all the elements in the array is "+sum);
        System.out.println("Average of all the element in the array is "+avg);
        sc.close();
    }
}
