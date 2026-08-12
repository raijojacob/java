package Tutorial3;

import java.util.Scanner;

public class minmaxofarr {
    public static void main(String[] args){
        
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter no. of elements :");
        int n=sc.nextInt();
        int[] arr =new int[n];
        System.out.println("Enter "+n+" numbers:");
        
        for (int i=0;i<n;i++) {
            arr[i]=sc.nextInt();
        }
        int min=arr[0],max=arr[0];
        for (int i=1;i<n;i++) {
            if (arr[i]>max){
                max=arr[i];
            }
            if (arr[i]<min){
                min=arr[i];
            }
        }
        System.out.println("Max element in the array is "+max);
        System.out.println("Min element in the array is "+min);
        sc.close();
    }
}
