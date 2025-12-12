public class CarpetCost {
    private RoomSize size;       // Aggregation
    private double costPerSqFt;

    // Constructor with safe copy
    public CarpetCost(RoomSize area, double cost) {
        this.size = new RoomSize(area); // copy constructor ensures safety
        this.costPerSqFt = cost;
    }

    // Calculate total cost
    public double getCost() {
        return size.getArea() * costPerSqFt;
    }

    // String representation
    @Override
    public String toString() {
        return String.format("%s%nThe cost per sq ft is: $%.2f%nThe total cost is: $%,.2f",
                size.toString(), costPerSqFt, getCost());
    }
}
