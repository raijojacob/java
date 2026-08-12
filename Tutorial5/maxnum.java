package Tutorial5;
import java.util.Vector;
public class maxnum {
    public static void main(String[] args) {

        Vector<Integer> num=new Vector<>();

        num.add(25);
        num.add(60);
        num.add(15);
        num.add(80);
        num.add(45);

        int max=num.get(0);

        for (int i:num) {
            if (i>max) {
                max=i;
            }
        }

        System.out.println("Maximum value = "+max);
    }
}

