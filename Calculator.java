import java.util.Scanner;
public class Calculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        float x; float y; float ans; int choice;
        while(true) {
            System.out.println("1.Addition\n2.Subtraction\n3.Multiplication\n4.Division\n5.Close calculator");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            if(choice != 5) {
                System.out.print("Enter 1st value: ");
                x = sc.nextFloat();
                System.out.print("Enter 2nt value: ");
                y = sc.nextFloat();
                switch(choice) {
                    case 1:
                        ans = x + y;
                        System.out.println("------------------------");
                        System.out.println("Addition: " + ans);
                        System.out.println("------------------------");
                    break;
                    case 2:
                        ans = x - y;
                        System.out.println("------------------------");
                        System.out.println("Subtraction: " + ans);
                        System.out.println("------------------------");
                    break;
                    case 3:
                        ans = x * y;
                        System.out.println("------------------------");
                        System.out.println("Multiplication: " + ans);
                        System.out.println("------------------------");
                    break;
                    case 4:
                        ans = x / y;
                        System.out.println("------------------------");
                        System.out.println("Division: " + ans);
                        System.out.println("------------------------");
                    break;
                    default:
                        System.out.println("------------------------");
                        System.out.println("Invalid choice");
                        System.out.println("------------------------");
                }
            }
            if(choice == 5) {
                System.out.println("------------------------");
                System.out.println("Closing Calculator......");
                System.out.println("------------------------");
                break;
            }
        }
        sc.close();
    } 
}
