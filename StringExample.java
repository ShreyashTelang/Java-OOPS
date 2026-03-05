import java.util.Scanner;
public class StringExample {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String complain; String key; String replace; String toreplace;

        // Taking input from user
        System.out.println("Please enter your complain: ");
        complain = sc.nextLine();

        // Displaying message
        System.out.println("-----------------------------------");
        System.out.println("Your complain is: \n" + complain);
        System.out.println("Your complain has been submitted.");
        System.out.println("-----------------------------------");

        // String operations
        System.out.println("Operations on string");

        // Trimming
        System.out.println("-----------------------------------");
        System.out.println("1. Remove leading and ending spaces: ");
        System.out.println(complain.trim());
        System.out.println("-----------------------------------");

        // Count total number of words and characters
        System.out.println("-----------------------------------");
        System.out.println("2. Count total number of character and words: ");
        String[] wordcount = complain.split(" ");
        System.out.println("Total number of character are: " + complain.length());
        System.out.println("Total number of words are: " + wordcount.length);
        System.out.println("-----------------------------------");

        // Convert message to uppercase and lowercase
        System.out.println("-----------------------------------");
        System.out.println("3. Uppercase: " + complain.toUpperCase() + "\nLowercase: " + complain.toLowerCase());
        System.out.println("-----------------------------------");

        // Detect keyword
        System.out.println("-----------------------------------");
        System.out.println("4. Detect keywords");
        System.out.println("Enter keyword you want to detect: ");
        key = sc.nextLine();
        if(complain.contains(key)) {
            System.out.println("Keyword found");
        } else {
            System.out.println("Keyword not found");
        }
        System.out.println("-----------------------------------");

        //Replace words
        System.out.println("-----------------------------------");
        System.out.println("5. Replace words");
        System.out.println("Enter word you want to replace: ");
        replace = sc.nextLine();
        System.out.println("Enter the word you want to replace " + replace + " with: ");
        toreplace = sc.nextLine();
        System.out.println("String after replacing words: \n" + complain.replace(replace, toreplace));
        System.out.println("-----------------------------------");

        // Display 1st and last character
        System.out.println("-----------------------------------");
        System.out.println("6. Display 1st and last character");
        char first = complain.charAt(0);
        char last = complain.charAt(complain.length() - 1);
        System.out.println("First character is " + first + " and last character is " + last);
        System.out.println("-----------------------------------");

        // Extract message review using substring
        System.out.println("-----------------------------------");
        int startindex, endindex;
        System.out.println("7. Extract message review using substring");
        System.out.println("Enter start index: ");
        startindex = sc.nextInt();
        System.out.println("Enter end index: ");
        endindex = sc.nextInt();
        String message = complain.substring(startindex, endindex);
        System.out.println(message);
        sc.nextLine();
        System.out.println("-----------------------------------");

        // Check starts with and end with
        System.out.println("-----------------------------------");
        String startwith1, endwith1;
        System.out.println("Enter the word you want to check string start with: ");
        startwith1 = sc.nextLine();
        System.out.println(complain.startsWith(startwith1));
        System.out.println("Enter the word you want to check string end with: ");
        endwith1 = sc.nextLine();
        System.out.println(complain.endsWith(endwith1));
        System.out.println("-----------------------------------");

        // Reverse the string
        System.out.println("-----------------------------------");
        String rev = "";
        for(int i = complain.length() - 1; i >= 0; i--) {
            rev = rev + complain.charAt(i);
        }
        System.out.println(rev);
        System.out.println("-----------------------------------");
        sc.close();
    }
}
