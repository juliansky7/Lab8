public class RoomSize {
    private String name;
    private double length;
    private double width;

    // Regular constructor
    public RoomSize(String inName, double inLen, double inWidth) {
        name = inName;
        length = inLen;
        width = inWidth;
    }

    // Copy constructor (safe aggregation)
    public RoomSize(RoomSize object2) {
        this.name = object2.name;
        this.length = object2.length;
        this.width = object2.width;
    }

    // Calculate area
    public double getArea() {
        return length * width;
    }

    // String representation
    @Override
    public String toString() {
        return String.format("Room Name: %s%nLength: %.2f%nWidth: %.2f%nArea: %.2f",
                name, length, width, getArea());
    }
}
