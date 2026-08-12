package javapgms;

public class RecFib {
    static int n1=0, n2=1, n3=0;
    
    void printFibo(int count){
        if(count>0){
            n3 = n1 + n2;
            n1 = n2;
            n2 = n3;
            System.out.print(" "+n3);
            printFibo(count-1);
        }
    }
    
    public static void main(String[] args) {
        RecFib ob=new RecFib();
        int count=20;
        System.out.print(n1+" "+n2);
        ob.printFibo(count-2);
    }
}