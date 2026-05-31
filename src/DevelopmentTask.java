public class DevelopmentTask extends Task {
    private double hourlyRate;
    private int hoursWorked;

    public DevelopmentTask(String taskName, double hourlyRate, int hoursWorked) {
        super(taskName); // This sends the taskName up to the parent Task class
        this.hourlyRate = hourlyRate;
        this.hoursWorked = hoursWorked;
    }

    // Polymorphism: We override the parent method with hourly math
    @Override
    public double calculateCost() {
        return hourlyRate * hoursWorked;
    }
}