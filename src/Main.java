import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        List<Client> clients = FileManager.loadClients();
        boolean running = true;

        System.out.println("Welcome to DevFlow!");

        while (running) {
            System.out.println("\n--- Main Menu ---");
            System.out.println("1. Add New Client");
            System.out.println("2. View All Clients");
            System.out.println("3. Calculate Billing");
            System.out.println("4. Save & Exit");
            System.out.print("Select an option: ");

            String choice = scanner.nextLine();

            try {
                switch (choice) {
                    case "1":
                        System.out.print("Enter Client ID: ");
                        String id = scanner.nextLine();
                        System.out.print("Enter Name: ");
                        String name = scanner.nextLine();
                        System.out.print("Enter Email: ");
                        String email = scanner.nextLine();
                        System.out.print("Enter Company: ");
                        String company = scanner.nextLine();

                        clients.add(new Client(id, name, email, company));
                        System.out.println("Client added successfully!");
                        break;
                    case "2":
                        if (clients.isEmpty()) {
                            System.out.println("No clients found.");
                        } else {
                            for (Client c : clients) {
                                c.displayClientInfo();
                            }
                        }
                        break;
                    case "3":
                        System.out.println("\n--- Calculate Dynamic Billing ---");
                        System.out.println("What type of task are you billing for?");
                        System.out.println("A. Development (Hourly Rate)");
                        System.out.println("B. Design / Funnel Build (Fixed Fee)");
                        System.out.print("Enter A or B: ");
                        String billType = scanner.nextLine().toUpperCase();

                        Task currentTask = null; // We set up the parent class here (Polymorphism)

                        if (billType.equals("A")) {
                            System.out.print("Enter task name (e.g., Backend Integration): ");
                            String taskName = scanner.nextLine();
                            System.out.print("Enter your hourly rate ($): ");
                            double rate = Double.parseDouble(scanner.nextLine());
                            System.out.print("Enter total hours worked: ");
                            int hours = Integer.parseInt(scanner.nextLine());

                            // Initialize as an hourly task
                            currentTask = new DevelopmentTask(taskName, rate, hours);

                        } else if (billType.equals("B")) {
                            System.out.print("Enter task name (e.g., Opt-in Page Build): ");
                            String taskName = scanner.nextLine();
                            System.out.print("Enter total flat fee ($): ");
                            double flatFee = Double.parseDouble(scanner.nextLine());

                            // Initialize as a fixed fee task
                            currentTask = new DesignTask(taskName, flatFee);

                        } else {
                            System.out.println("Invalid selection. Returning to main menu.");
                            break;
                        }

                        // The Magic of Polymorphism:
                        // Notice how we use the EXACT same command below regardless of which option you picked.
                        System.out.println("\n==================================");
                        System.out.println("Total Billing for " + currentTask.getTaskName() + ": $" + currentTask.calculateCost());
                        System.out.println("==================================");
                        break;
                    case "4":
                        FileManager.saveClients(clients);
                        running = false;
                        System.out.println("Exiting DevFlow. Goodbye!");
                        break;
                    default:
                        System.out.println("Invalid option. Please enter a number from 1 to 4.");
                }
            } catch (Exception e) {
                System.out.println("An error occurred. Please ensure your inputs are correct.");
            }
        }
        scanner.close();
    }
}