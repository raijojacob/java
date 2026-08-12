package Tutorial4;

import java.util.Scanner;

class circle{
    double radius;

    circle(double radius){
        this.radius=radius;
    }
    void area(){
        double ar=3.14*radius*radius;
        System.out.println("area of circle: "+ar);
    }
    void circumference(){
        double cf=2*3.14*radius;
        System.out.println("circumference of circle: "+cf);
    }
}
 public class circlee {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the radius of circle:");
        double r=sc.nextDouble();
        circle c=new circle(r);
        c.area();
        c.circumference();
        sc.close();
    }
 }