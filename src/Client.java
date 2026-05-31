public class Client {
    // 1. Private variables (Encapsulation in action)
    private String clientId;
    private String name;
    private String email;
    private String company;

    // 2. Constructor (Sets the initial state when a new Client is created)
    public Client(String clientId, String name, String email, String company) {
        this.clientId = clientId;
        this.name = name;
        this.email = email;
        this.company = company;
    }

    // 3. Getters (To safely read the data)
    public String getClientId() {
        return clientId;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getCompany() {
        return company;
    }

    // 4. Setters (To safely update the data)
    public void setName(String name) {
        this.name = name;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setCompany(String company) {
        this.company = company;
    }

    // 5. Helper method to easily print client details later
    public void displayClientInfo() {
        System.out.println("ID: " + clientId + " | Name: " + name + " | Company: " + company + " | Email: " + email);
    }
}