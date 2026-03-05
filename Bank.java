import java.util.Scanner;
class BankManagment {
    Scanner sc = new Scanner(System.in);
    long accno;
    String holdername;
    double deposite, withdrawl, intialbalance;
    
    BankManagment(long no, String name, double balance) {
        accno = no;
        holdername = name;
        intialbalance = balance;
    }
    
    void depositemoney() {
        System.out.print("Enter amount you want to deposite: ");
        deposite = sc.nextInt();
        System.out.println(deposite + " amount deposite successfully");
        intialbalance += deposite;
        System.out.println("Your new balance is: " + intialbalance);
    }
    
    void withdrawlmoney() {
        System.out.print("Enter amount you want to withdraw: ");
        withdrawl = sc.nextInt();
        if(withdrawl > intialbalance) {
            System.out.println("Insufficient funds");
        } else {
            System.out.println(withdrawl + " withdrawl successfully");
            intialbalance -= withdrawl;
            System.out.println("Your new balance is: " + intialbalance);
        }
    }
    
    void display() {
        System.out.println("-------------Account Detailes-------------");
        System.out.println("Account holder name is: " + holdername);
        System.out.println("Account number: " + accno);
        System.out.println("Total balance is: " + intialbalance);
        System.out.println("-------------Account Detailes-------------");
    }
}

class Bank {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        long accno;
        String holdername;
        double intialbalance;
        int caseno;
        
        System.out.println("Enter account detail: ");
        System.out.println("Enter account holder name: ");
        holdername = sc.nextLine();
        System.out.println("Enter account number: ");
        accno = sc.nextLong();
        System.out.println("Enter intial balance: ");
        intialbalance = sc.nextDouble();
        System.out.println("Acount detailes saved.");
        BankManagment bank = new BankManagment(accno, holdername, intialbalance);
        
        while(true) {
            System.out.println("What do you want to do: ");
            System.out.println("1. Display account display.\n2. Deposite money.\n3. Withdraw money.\n4. Exit.\n");
            System.out.println("Please enter your choise: ");
            caseno = sc.nextInt();
            switch(caseno) {
                case 1:
                    bank.display();
                break;
                case 2:
                    bank.depositemoney();
                break;
                case 3:
                    bank.withdrawlmoney();
                break;
                case 4:
                    System.out.println("Exiting...");
                break;
                default:
                    System.out.println("Please enter correct choise.");
            }
            if(caseno == 4) {
                break;
            }
        }
        sc.close();
    }
}