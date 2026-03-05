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

class Student extends College {
    String Studentname;
    Student() {
        System.out.print("Enter your name: ");
        Studentname = sc.nextLine();
    }
    void displayStudent() {
        System.out.println("Your name is: " + Studentname);
    }
}

class Department extends Student {
    String department;
    Department() {
        System.out.print("Enter your department: ");
        department = sc.nextLine();
    }
    void displayDepartment() {
        System.out.println("Your department is: " + department);
    }
}

public class Multilevel_Inheritance {
    public static void main(String[] args) {
        Department d = new Department();
        d.displayCollege();
        d.displayStudent();
        d.displayDepartment();
    }
}
