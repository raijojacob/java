package Tutorial4;
import java.util.Scanner;

class bankaccount{
    int accountnumber;
    String accountholder;
    double balance;

    bankaccount(int accountnumber,String accountholder,double balance){
        this.accountnumber=accountnumber;
        this.accountholder=accountholder;
        this.balance=balance;
    }
    void deposit(double amount){
        balance+=amount;
        System.out.println("deposited amount: "+amount);
        System.out.println("new balance: "+balance);
    }
    void displaydetails(){
        System.out.println("------account details------");
        System.out.println("account number: "+accountnumber);
        System.out.println("account holder: "+accountholder);
        System.out.println("balance: "+balance);
    }
}

public class bankacc{
    public static void main(String args[]){
        int accountnumber;
        String accountholder;
        double balance,amount;
        Scanner sc=new Scanner(System.in);
        System.out.println("enter account number:");
        accountnumber=sc.nextInt();
        sc.nextLine();
        System.out.println("enter account holder name:");
        accountholder=sc.nextLine();
        System.out.println("enter balance:");
        balance=sc.nextDouble();
        bankaccount b=new bankaccount(accountnumber, accountholder, balance);
        b.displaydetails();
        System.out.println("----------------------------");
        System.out.println("enter amount to deposit:");
        amount=sc.nextDouble();
        b.deposit(amount);
        sc.close();
    }
}