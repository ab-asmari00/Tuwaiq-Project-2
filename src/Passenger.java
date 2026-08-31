public abstract class Passenger {

    private String name;
    private String id;
    private Car reservedCar;
    private double tripCost;

    public Passenger() {}

    public Passenger(String name, String id, Car reservedCar) {
        this.name = name;
        this.id = id;
        this.reservedCar = reservedCar;
    }

    public void display() {
        System.out.println("Name: " + name + " | ID: " + id + " | Reserved Car: " + reservedCar + " | Trip price: " + tripCost);
    }

    public abstract void reserveCar(Car car) throws Exception;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public Car getReservedCar() {
        return reservedCar;
    }

    public void setReservedCar(Car reservedCar) {
        this.reservedCar = reservedCar;
    }

    public double getTripCost() {
        return tripCost;
    }

    public void setTripCost(double tripCost) {
        this.tripCost = tripCost;
    }
}
