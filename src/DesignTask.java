public class DesignTask extends Task {
    private double flatFee;

    public DesignTask(String taskName, double flatFee) {
        super(taskName);
        this.flatFee = flatFee;
    }

    // Polymorphism: We override the exact same method, but use flat fee math instead
    @Override
    public double calculateCost() {
        return flatFee;
    }
}