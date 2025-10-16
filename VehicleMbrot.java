public class VehicleMbrot {
    String brand;
    int year;

    public VehicleMbrot(String brand, int year) {
        this.brand = brand;
        this.year = year;
    }

    public void displayInfo() {
        System.out.println("Brand: " + brand);
        System.out.println("Year: " + year);
    }
}
