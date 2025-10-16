class CarLos extends VehicleMbrot {
    String model;
    String fuelType;

    public CarLos(String brand, int year, String model, String fuelType) {
        super(brand, year);
        this.model = model;
        this.fuelType = fuelType;
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Model: " + model);
        System.out.println("Fuel Type: " + fuelType);
    }
}

class Motorcycle extends VehicleMbrot {
    int engineCapacity;
    String type;

    public Motorcycle(String brand, int year, int engineCapacity, String type) {
        super(brand, year);
        this.engineCapacity = engineCapacity;
        this.type = type;
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Engine Capacity: " + engineCapacity + " cc");
        System.out.println("Type: " + type);
    }
}