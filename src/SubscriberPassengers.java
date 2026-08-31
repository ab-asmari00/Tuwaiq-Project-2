public class SubscriberPassengers extends Passenger{

    private double discount = 0.5;

    public SubscriberPassengers(String name, String id, Car reservedCar) {
        super(name, id, reservedCar);
    }

    @Override
    public void reserveCar(Car car) throws Exception {
        car.addPassenger(this);
        double newCost = car.getRoute().getPrice() * getDiscount();
        setTripCost(newCost);
        setReservedCar(car);
        System.out.println("Car reserved successfully with discount coupon [" + (discount * 100) + "%]");
        System.out.println("Car info: " + car);
    }

    @Override
    public void display() {
        System.out.println("[Subscriber Passengers] | Discount = " + getDiscount()*100 +"%");
        super.display();
    }

    public double getDiscount() {
        return discount;
    }

    public void setDiscount(double discount) {
        this.discount = discount;
    }
}
