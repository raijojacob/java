package Tutorial3;

import java.util.Scanner;

public class arrsearch {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the number of elements: ");
        int n=sc.nextInt();
        int[] arr=new int[n];

        System.out.println("Enter "+n+" numbers:");
        for (int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        System.out.print("Enter the number to search for: ");
        int t=sc.nextInt();
        boolean f=false;
        for (int i=0;i<n;i++) {
            if (arr[i]==t){
                System.out.println(t+" was found at position "+(i+1));
                f=true;
                break;
            }
        }

        if (f==false) {
            System.out.println(t+" was not found in the array");
        }

        sc.close();
    }
}
