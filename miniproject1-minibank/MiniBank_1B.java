import java.util.Scanner;

public class MiniBank_1B {

    record BankInfo(String name, String branch) {
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        BankInfo bank = new BankInfo("MiniBank", "Anand Branch");

        System.out.println("==========================");
        System.out.println(bank);
        System.out.println("==============================");

        boolean running = true;

        while (running) {

            System.out.println("\n--- MENU ---");
            System.out.println("1.Open Account");
            System.out.println("2. Deposit");
            System.out.println("3.Withdraw");
            System.out.println("4. Transfer");
            System.out.println("5.Exit");
            System.out.print("Enter choice : ");

            int choice = sc.nextInt();

            String message = switch (choice) {
                case 1 -> "OPEN_ACCOUNT - To be implemented later.";
                case 2 -> "DEPOSIT - To be implemented later.";
                case 3 -> "WITHDRAW - To be implemented later.";
                case 4 -> "TRANSFER - To be implemented later.";
                case 5 -> {
                    running = false;
                    yield "EXIT - Thank you for using MiniBank!";
                }
                default -> "Invalid choice!";
            };

            System.out.println(message);
        }

        sc.close();
    }
}