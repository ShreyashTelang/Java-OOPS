import java.util.Scanner;
public class Factorial {
    public static int calculatefactorial(int n) {
        if(n == 0) {
            return 1;
        } else {
            return n * calculatefactorial(n -1);
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num;
        System.out.println("Enter any number: ");
        num = sc.nextInt();
        int factorial = calculatefactorial(num);
        System.out.println("Factorial of " + num + " is " + factorial);
        sc.close();
    }
}
