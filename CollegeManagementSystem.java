class Person {
    String name;
    int age;

    Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    void displayPerson() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }
}

class Student extends Person {
    int rollNo;

    Student(String name, int age, int rollNo) {
        super(name, age);
        this.rollNo = rollNo;
    }

    void displayStudent() {
        displayPerson();
        System.out.println("Roll Number: " + rollNo);
    }
}

class Teacher extends Person {
    String subject;

    Teacher(String name, int age, String subject) {
        super(name, age);
        this.subject = subject;
    }

    void displayTeacher() {
        displayPerson();
        System.out.println("Subject Taught: " + subject);
    }
}

class ResearchStudent extends Student {
    String researchTopic;

    ResearchStudent(String name, int age, int rollNo, String researchTopic) {
        super(name, age, rollNo);
        this.researchTopic = researchTopic;
    }

    void displayResearchStudent() {
        displayStudent();
        System.out.println("Research Topic: " + researchTopic);
    }
}

public class CollegeManagementSystem {
    public static void main(String[] args) {

        System.out.println("Student Details");
        Student s = new Student("Amit", 20, 101);
        s.displayStudent();

        System.out.println("\nTeacher Details");
        Teacher t = new Teacher("Dr. Sharma", 45, "Computer Science");
        t.displayTeacher();

        System.out.println("\nResearch Student Details");
        ResearchStudent rs = new ResearchStudent(
                "Neha", 24, 201, "Artificial Intelligence"
        );
        rs.displayResearchStudent();
    }
}
