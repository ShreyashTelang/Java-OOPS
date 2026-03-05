import java.util.Scanner;

class College {
    String clgname;
    Scanner sc = new Scanner(System.in);
    College() {
        System.out.print("Enter college name: ");
        clgname = sc.nextLine();
    }
    void displayCollege() {
        System.out.println("College Name: " + clgname);
    }
}

class Department extends College {
    String department;
    Department() {
        System.out.print("Enter your department: ");
        department = sc.nextLine();
    }
    void displayDepartment() {
        System.out.println("Your department is: " + department);
    }
}

public class Single_Inheritance {
    public static void main(String[] args) {
        Department d = new Department();
        d.displayCollege();
        d.displayDepartment();
    }
}
