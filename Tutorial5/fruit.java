package Tutorial5;
import java.util.Vector;
public class fruit {
    public static void main(String[] args) {
        Vector<String> fruits=new Vector<>();
        fruits.add("Apple");
        fruits.add("Banana");
        fruits.add("Orange");
        fruits.add("Mango");
        fruits.add("Grapes");
        for (String fruit:fruits) {
            System.out.println(fruit);
        }
    }
}
