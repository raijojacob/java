package javapgms;
class myBook{
String title;
String author;
double price;
myBook(){
    title="unknown";
    author="not assigned";
    price=0.0;

}
myBook(String t,String a,double p){
    title=t;
    author=a;
    price=p;
}
void display(){
    System.out.println("Title: "+title);
    System.out.println("Author: "+author);
    System.out.println("Price: "+price);
}
}


public class Book {
    public static void main(String[] args){
        myBook b=new myBook();
        myBook b1=new myBook("abc","def",100.00);
        b.display();
        b1.display();

    }
}
