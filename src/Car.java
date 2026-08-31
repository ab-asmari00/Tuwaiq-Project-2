import java.util.ArrayList;

public class Car {

    private String code;
    private final Route route;
    private int maxCapacity;
    private ArrayList<Passenger> passengers = new ArrayList<>();

    public Car(String code, Route route, int maxCapacity) throws Exception {
        this.code = code;
        this.route = route;
        this.setMaxCapacity(maxCapacity);
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public Route getRoute() {
        return route;
    }

    public int getMaxCapacity() {
        return maxCapacity;
    }

    public void setMaxCapacity(int maxCapacity) throws Exception {
        if (maxCapacity < 1)
            throw new Exception("Max Capacity can't be less than one");
        this.maxCapacity = maxCapacity;
    }

    public void addPassenger(Passenger passenger) throws Exception {
        if(passengers.size() < getMaxCapacity())
            passengers.add(passenger);
        else
            throw new Exception("Car is full can't add people");
    }

    public ArrayList<Passenger> getPassengers() {
        return passengers;
    }

    public void setPassengers(ArrayList<Passenger> passengers) {
        this.passengers = passengers;
    }

    public String toString() {
        return "Car{" +
                "code='" + code + '\'' +
                ", route=" + route +
                ", maxCapacity=" + maxCapacity +
                '}';
    }
}
