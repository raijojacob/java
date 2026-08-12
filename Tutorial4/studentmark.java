package Tutorial4;
import java.util.Scanner;

class marks{
    int mark1,mark2,mark3;

    marks(int mark1,int mark2,int mark3){
        this.mark1=mark1;
        this.mark2=mark2;
        this.mark3=mark3;
    }
    void displayy(){
        int total=mark1+mark2+mark3;
        float avg=total/3;
        System.out.println("Total marks: "+total);
        System.out.println("Average marks: "+avg);
    }
}

public class studentmark{
    public static void main(String args[]){
        int mark1,mark2,mark3;
        Scanner sc=new Scanner(System.in);
        System.out.println("enter mark1:");
        mark1=sc.nextInt();
        System.out.println("enter mark2:");
        mark2=sc.nextInt();
        System.out.println("enter mark3:");
        mark3=sc.nextInt();
        marks m=new marks(mark1,mark2,mark3);
        m.displayy();
        sc.close();
    }
}