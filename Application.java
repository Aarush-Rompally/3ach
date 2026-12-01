import java.util.*;
class Application {

    private static Map<Integer, String> usernamePasswordMap = new HashMap<>(Map.of(
        111, "111",
        222, "222",
        333, "333"
    ));
    private static Map<Integer, Entity> usernameEntityMap = new HashMap<>(Map.of(
        111, new ACHOperator(111, "111"),
        222, new FinInstitution(222, "222", "2000.00"),
        333, new FinInstitution(333, "333", "4000.00")
    ));

    static void start() {
        System.out.println("Welcome to 3ACH. Please enter your login credentials.");
        Scanner sc = new Scanner(System.in);

        Integer username = 0;
        String password = "";
        int counter = 0;

        while(!Objects.equals(usernamePasswordMap.get(username), password)) {
            if(counter != 0) {System.out.println("The username/password was incorrect. Please try again.");}
            System.out.print("Username: ");
            try {
                username = sc.nextInt();
                sc.nextLine();
                System.out.print("Password: ");
                password = sc.nextLine();
                counter = 1;
            } catch(InputMismatchException e) {
                System.out.println("The username you entered is invalid. Please try again.");
                sc.nextLine();
                counter = 0;
            }
        }
        System.out.println("Success! Logging you in.");
        Entity role = usernameEntityMap.get(username);
        role.start(sc);
    }

    static void requestTransaction(String code, Integer originator, String recipient, Scanner sc) {
        System.out.println("To be implemented!");
    }

}