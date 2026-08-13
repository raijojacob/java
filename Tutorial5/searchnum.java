package Tutorial5;
import java.util.*;
public class searchnum {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        Vector<String> items=new Vector<>();
        items.add("pen");
        items.add("notebook");
        items.add("eraser");
        items.add("marker");
        System.out.print("enter an item name: ");
        String item=sc.nextLine();
        if (items.contains(item)) {
            System.out.println("Item found");
        } 
        else {
            System.out.println("Item not found");
        }
        sc.close();
    }
}


