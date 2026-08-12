package Tutorial5;
import java.util.Vector;
public class numsum {
    public static void main(String[] args) {
        Vector<Integer>num=new Vector<>();
        num.add(10);
        num.add(20);
        num.add(30);
        num.add(40);
        num.add(50);
        int sum=0;

        for (int i:num) {
            sum=sum+i;
        }

        System.out.println("Sum = "+sum);
    }
}

