package Tutorial4;
import java.util.Scanner;

class books{
    String title;
    String author;
    double price;

    books(String title,String author,double price){
        this.title=title;
        this.author=author;
        this.price=price;
    }
    void display(){
        System.out.println("------Book Details------");
        System.out.println("title: "+title);
        System.out.println("author: "+author);
        System.out.println("price: "+price);
    }
}
public class bookinfo {
    public static void main(String[] args) {
        books b[]=new books[2];
        Scanner sc=new Scanner(System.in);
        for (int i=0;i<2;i++){
        System.out.println("Enter details of book "+(i+1));
        System.out.println("enter book title: ");
        String title=sc.nextLine();
        System.out.println("enter book author: ");
        String author=sc.nextLine();
        System.out.println("enter book price: ");
        double price=sc.nextDouble();
        sc.nextLine();
        b[i]=new books(title, author, price);
        }
    b[0].display();
    b[1].display();
    sc.close();
}}
