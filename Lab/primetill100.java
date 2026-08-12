package Lab;

public class primetill100 {
    public static void main(String[] args) {
        System.out.println("prime numbers between 1 and 100 : ");
        for (int i=2;i<=100;i++) {
            boolean flg=true;
            for (int j=2;j<=i/2;j++) {
                if (i%j==0) {
                    flg=false;
                    break;
                }
            }
            if (flg) {
                System.out.println(i);
            }
        }
    }
}

