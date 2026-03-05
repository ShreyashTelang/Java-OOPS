import java.util.Scanner;

public class Student {
     public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of students: ");
        int n = sc.nextInt();
        int[] marks = new int[n];
        for (int i = 0; i < n; i++) {
            while (true) {
                System.out.print("Enter marks for student " + (i + 1) + " (0-100): ");
                int m = sc.nextInt();
                if (m >= 0 && m <= 100) {
                    marks[i] = m;
                    break;
                } else {
                    System.out.println("Invalid marks! Please enter marks between 0 and 100.");
                }
            }
        }
        System.out.println("\n----- Student Marks & Result -----");
        int sum = 0;
        for (int i = 0; i < n; i++) {
            System.out.print("Student " + (i + 1) + " : " + marks[i] + " -> ");

            if (marks[i] >= 40) {
                System.out.println("Pass");
            } else {
                System.out.println("Fail");
            }

            sum += marks[i];
        }
        double average = (double) sum / n;
        System.out.println("\nClass Average Marks = " + average);
        System.out.println("Overall Class Performance: ");
        if (average >= 75) {
            System.out.println("Distinction");
        } else if (average >= 60) {
            System.out.println("First Class");
        } else if (average >= 50) {
            System.out.println("Second Class");
        } else {
            System.out.println("Needs Improvement");
        }

        sc.close();
    }
}
