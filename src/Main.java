import java.util.Scanner;

class Main {

        public static void main(String[] args) {

            Scanner input = new Scanner(System.in);

            int correctPin = 1234;
            int enteredPin;
            int attempts = 3;
            double balance = 2500.75;
            int choice;
            double amount;
            boolean running = true;
            int transactions = 0;

            do {

                System.out.print("Enter your PIN: ");
                enteredPin = input.nextInt();

                if (enteredPin == correctPin) {

                    System.out.println("Login Successful");

                } else {

                    attempts--;

                    System.out.println("Wrong PIN");
                    System.out.println("Remaining Attempts: " + attempts);

                }

            } while (enteredPin != correctPin && attempts > 0);

            if (attempts == 0) {

                System.out.println("Your account has been locked.");
            }


            if (enteredPin == correctPin) {

                while (running) {

                    System.out.println("\n========== ATM ==========");
                    System.out.println("1. Check Balance");
                    System.out.println("2. Deposit");
                    System.out.println("3. Withdraw");
                    System.out.println("4. Show Account Status");
                    System.out.println("5. Exit");
                    System.out.print("Choose an option: ");

                    choice = input.nextInt();

                    switch (choice) {

                        case 1:
                            System.out.println("Current Balance: " + balance);
                            break;

                        case 2:
                            System.out.print("Enter deposit amount: ");
                            amount = input.nextDouble();

                            if (amount > 0) {
                                balance += amount;
                                transactions++;
                                System.out.println("Deposit successful.");
                                System.out.println("Current Balance: " + balance);
                            } else {
                                System.out.println("Invalid amount.");
                            }

                            break;

                        case 3:
                            System.out.print("Enter withdrawal amount: ");
                            amount = input.nextDouble();

                            if (amount > 0) {

                                if (amount <= balance) {
                                    balance -= amount;
                                    transactions++;
                                    System.out.println("Withdrawal successful.");
                                    System.out.println("Current Balance: " + balance);
                                } else {
                                    System.out.println("Insufficient balance.");
                                }

                            } else {
                                System.out.println("Invalid amount.");
                            }

                            break;

                        case 4:

                            if (balance >= 5000) {
                                System.out.println("Account Status: VIP Customer");
                            } else if (balance >= 1000) {
                                System.out.println("Account Status: Regular Customer");
                            } else {
                                System.out.println("Account Status: Low Balance");
                            }

                            break;

                        case 5:

                            System.out.println("Thank you for using our ATM.");
                            System.out.println("Total Transactions: " + transactions);

                            running = false;
                            break;

                        default:

                            System.out.println("Invalid option.");
                            break;
                    }

                }

            }

            input.close();

        }

}
