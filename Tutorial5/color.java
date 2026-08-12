package Tutorial5;
import java.util.Vector;
public class color {
    public static void main(String[] args) {
        Vector<String> colors = new Vector<>();
        colors.add("Red");
        colors.add("Green");
        colors.add("Blue");
        colors.add("Yellow");
        colors.remove("Green"); //removes
        System.out.println("Final contents of the vector:");
        for (String color : colors) {
            System.out.println(color);
        }
    }
}


