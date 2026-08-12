package Tutorial2;

import java.util.Scanner;

public class calc {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter first number: ");
        double num1=sc.nextDouble();
        System.out.print("Enter second number: ");
        double num2=sc.nextDouble();
        System.out.print("Enter an operator (+, -, *, /): ");
        String op=sc.next();
        switch (op) {
            case "+":
                System.out.println(num1+" + "+num2+" = "+(num1+num2));
                break;
            case "-":
                System.out.println(num1+" - "+num2+" = "+(num1-num2));
                break;
            case "*":
                System.out.println(num1+" * "+num2+" = "+(num1*num2));
                break;
            case "/":
                if (num2==0){
                    System.out.println("Cannot divide with Zero!! Choose another number");
                    break;
                }
                System.out.println(num1+" / "+num2+" = "+(num1/num2));
                break;
            default:
                System.out.println("Invalid operator!");
        }

        sc.close();
    }
}