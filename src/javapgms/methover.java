package javapgms;
class Human{
	   //Overridden method
	   public void eat()
	   {
	System.out.println("human is eating");
	   }
	}
	class Boy extends Human{
	   //Overriding method
	   public void eat(){
	 System.out.println("boy is eating");
	 }
	}
public class methover {
	public static void main( String args[]){
	  Boy obj = new Boy();
	  Human  obj1 = new   Human();  

	      obj.eat();
	      obj1.eat();
	   }

	}