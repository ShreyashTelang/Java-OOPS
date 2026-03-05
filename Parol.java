import java.util.Scanner;
class Employee {
    int id;
    String name;
    double basicsalary, grosssalary, netsalary;
    double HRA, DA, PF, TAX;

    Employee(int empid, String empname, double empsalary) {
        id = empid;
        name = empname;
        basicsalary = empsalary;
    }

    void calculatesalary() {
        HRA = 0.20 * basicsalary;
        DA = 0.10 * basicsalary;
        PF = 0.12 * basicsalary;
        TAX = 0.50 * basicsalary;

        grosssalary = basicsalary + HRA + DA;
        netsalary = grosssalary + (TAX - PF);
    }

    void display() {
        System.out.println("---------------------Employee payment slip---------------------");
        System.out.println("Name of employee is: " + name);
        System.out.println("ID of employee is: " + id);
        System.out.println("Basic Salary of employee is: " + basicsalary);
        System.out.println("HRA of emploee is: " + HRA);
        System.out.println("DA of emploee is: " + DA);
        System.out.println("PF of emploee is: " + PF);
        System.out.println("TAX of emploee is: " + TAX);
        System.out.println("Gross Salary of employee is: " + grosssalary);
        System.out.println("Net Salary of employee is: " + netsalary);
        System.out.println("---------------------Employee payment slip---------------------");
    }
    }

public class Parol {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int id;
        String name;
        double basicsalary;

        System.out.println("Enter employee id: ");
        id = sc.nextInt();
        sc.nextLine();

        System.out.println("Enter employee name: ");
        name = sc.nextLine();

        System.out.println("Enter employee basic salary: ");
        basicsalary = sc.nextDouble();

        Employee emp = new Employee(id, name, basicsalary);
        emp.calculatesalary();
        emp.display();
        
        sc.close();
    }
}
