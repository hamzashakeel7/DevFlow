import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class FileManager {
    private static final String FILE_NAME = "clients.txt";

    // Write clients to file (Create/Update)
    public static void saveClients(List<Client> clients) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(FILE_NAME))) {
            for (Client c : clients) {
                // Saving data as a comma-separated string
                writer.println(c.getClientId() + "," + c.getName() + "," + c.getEmail() + "," + c.getCompany());
            }
            System.out.println("Data saved successfully.");
        } catch (IOException e) {
            System.out.println("Error saving data: " + e.getMessage());
        }
    }

    // Read clients from file (Read)
    public static List<Client> loadClients() {
        List<Client> clients = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length == 4) {
                    clients.add(new Client(parts[0], parts[1], parts[2], parts[3]));
                }
            }
        } catch (FileNotFoundException e) {
            // File doesn't exist yet, which is completely fine on the first run
        } catch (IOException e) {
            System.out.println("Error loading data: " + e.getMessage());
        }
        return clients;
    }
}