import java.util.Date;
import java.util.Scanner;
public class MainProject {
    public static void main(StringExample[] args) {
        Scanner sc = new Scanner(System.in);
        int age;
        System.out.print("Enter your age: ");
        age = sc.nextInt();
        System.out.println("My age is: " + age);
        Date now = new Date();
        System.out.print("Recorded on:");
        System.out.println(now);
        sc.close();
    }
}
