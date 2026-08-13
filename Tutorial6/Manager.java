package Tutorial6;

public class Manager extends Employee {
    public Manager(int salary) {
        super(salary);
    }
    public void displaySalary() {
        System.out.println("Salary: " + salary);
        showSalary();
    }
    public static void main(String[] args) {
        Manager manager = new Manager(50000);
        manager.displaySalary();
    }}