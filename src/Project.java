public class Project {
    // 1. Private variables for Encapsulation
    private String projectId;
    private String projectName;
    private Client client; // This links directly to your Client.java class
    private String status;

    // 2. Constructor
    public Project(String projectId, String projectName, Client client, String status) {
        this.projectId = projectId;
        this.projectName = projectName;
        this.client = client;
        this.status = status;
    }

    // 3. Getters
    public String getProjectId() {
        return projectId;
    }

    public String getProjectName() {
        return projectName;
    }

    public Client getClient() {
        return client;
    }

    public String getStatus() {
        return status;
    }

    // 4. Setters
    public void setProjectName(String projectName) {
        this.projectName = projectName;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    // 5. Helper method to print project details
    public void displayProjectInfo() {
        System.out.println("--- Project Details ---");
        System.out.println("Project ID: " + projectId);
        System.out.println("Project Name: " + projectName);
        System.out.println("Status: " + status);
        // We pull the client's name and company directly from the linked Client object
        System.out.println("Assigned To: " + client.getName() + " (" + client.getCompany() + ")");
        System.out.println("-----------------------");
    }
}