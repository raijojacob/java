package Tutorial4;
import java.util.Scanner;

class employee {
int empid;
String empname;
double salary;

employee(int empid, String empname, double salary){
    this.empid=empid;
    this.empname=empname;
    this.salary=salary;
}
void displayemployee(){
    System.out.println("Employee id: "+empid);
    System.out.println("Employee name: "+empname);
    System.out.println("Employee salary: "+salary);
}}

public class employeemain{
public static void main(String args[]){
    employee emp[]=new employee[2];
    Scanner sc=new Scanner(System.in);
    for (int i=0;i<2;i++){
    System.out.println("Details of employee "+(i+1));
    System.out.println("Enter id:");
    int id=sc.nextInt();
    System.out.println("Enter name:");
    String name=sc.next();
    System.out.println("Enter salary:");
    double sal=sc.nextDouble();
    emp[i]=new employee(id, name, sal);
    
    }
    System.out.println("------Employee 1 Deatils------");
    emp[0].displayemployee();
    System.out.println("------Employee 2 Deatils------");
    emp[1].displayemployee();
    sc.close();
}}

