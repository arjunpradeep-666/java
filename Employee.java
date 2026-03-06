import java.util.Scanner;
public class Employee
{
    int empno;
    String ename;
    void getData()
    {
        Scanner scan = new Scanner(System.in);
        System.out.println("\n\n Enter Employee Name:");
        ename=scan.nextLine();
        System.out.println("\n\n Enter Employee no:");
        empno=scan.nextInt();
    }
    void display()
    {
        System.out.println("Employee Name:"+ename);
        System.out.println("Employee Name:"+empno);
    }
    public static void main(String []args){
        Employee e = new Employee();
        e.getData();
        System.out.println("\n\n Employee Details:");
        System.out.println("\n\n--------\n");
        e.display();
    }
}
