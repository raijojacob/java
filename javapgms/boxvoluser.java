//package javapgms;
import java.util.Scanner;

class Box{
    double width;
    double height;
    double depth;

    double volume() {
        return (width * height * depth);
    }
}

public class boxvoluser {
    public static void main(String[] args) {
        Box mybox = new Box();
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter width: ");
        mybox.width = scanner.nextDouble();
        System.out.print("Enter height: ");
        mybox.height = scanner.nextDouble();
        System.out.print("Enter depth: ");
        mybox.depth = scanner.nextDouble();

        double vol = mybox.volume();
        System.out.println("Volume is " + vol);
        scanner.close();
    }
} 
