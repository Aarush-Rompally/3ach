import java.util.*;
abstract class Entity {
    protected final Integer ID;
    protected String password;
    Entity(Integer ID, String password) {
        this.ID = ID;
        this.password = password;
    }
    abstract void start(Scanner sc);
}

class ACHOperator extends Entity {
    private List<Transaction> transactions = new ArrayList<>();
    ACHOperator(Integer ID, String password) {super(ID, password);}
    @Override
    void start(Scanner sc) {
        int input = 0;
        int counter = 0;
        while(input != 3) {
            if(counter != 0) {
                System.out.println("Invalid input. Please try again.");
                counter = 0;
            }
            System.out.println("Please select an action to take. Enter 1 to view transaction logs. Enter 2 to view account details. Enter 3 to log out.");
            try {input = sc.nextInt();} catch(InputMismatchException e) {counter = 1;}
            sc.nextLine();
            if(counter != 1) {
                if(input == 1) {
                    for(Transaction item : transactions) {System.out.println(item.toString());}
                    System.out.println("");
                } else if(input == 2) {
                    System.out.println("ID: %d, Password: %s".formatted(this.ID, this.password));
                } else {counter = 1;}
            }
        }
        System.out.println("Logging out. Thank you for using 3ACH.");
        Application.start();
    }
}

class FinInstitution extends Entity {
    private String balance;
    FinInstitution(Integer ID, String password, String balance) {
        super(ID, password);
        this.balance = balance;
    }
    @Override
    void start(Scanner sc) {
        int input = 0;
        int counter = 0;
        while(input != 3) {
            if(counter != 0) {
                System.out.println("Invalid input. Please try again.");
                counter = 0;
            }
            System.out.println("Please select an action to take. Enter 1 to send a credit/debit request. Enter 2 to view balance. Enter 3 to log out.");
            try {input = sc.nextInt();} catch(InputMismatchException e) {counter = 1;}
            sc.nextLine();
            if(counter != 1) {
                if(input == 1) {
                    System.out.println("Please enter 'C' for credit and 'D' for debit.");
                    String secInput = sc.nextLine();
                    String thrInput;
                    if(secInput.equals("C") || secInput.equals("D")) {
                        if(secInput.equals("C")) {secInput = "credit";} else {secInput = "debit";}
                        System.out.println("Please enter the recipient ID.");
                        thrInput = sc.nextLine();
                        System.out.println("Requesting transaction");
                        Application.requestTransaction(secInput, this.ID, thrInput, sc);
                    } else {counter = 1;}
                } else if(input == 2) {
                    System.out.println("Balance: %s".formatted(this.balance));
                } else {counter = 1;}
            }
        }
        System.out.println("Logging out. Thank you for using 3ACH.");
        Application.start();
    }
}