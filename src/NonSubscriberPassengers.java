public class NonSubscriberPassengers extends Passenger{

    private boolean discountCoupon;
    private double discount = 0.1;

    public NonSubscriberPassengers(String name, String id, Car reservedCar, boolean discountCoupon) {
        super(name, id, reservedCar);
        this.discountCoupon = discountCoupon;
    }

    @Override
    public void reserveCar(Car car) throws Exception {
        car.addPassenger(this);
        if (isDiscountCoupon()) {
            double newCost = car.getRoute().getPrice() - (car.getRoute().getPrice() * discount);
            setTripCost(newCost);
            setReservedCar(car);
            System.out.println("Car reserved successfully with discount coupon [" + (discount * 100) + "%]");
            System.out.println("Car info: " + car);
        } else {
            double newCost = car.getRoute().getPrice();
            setTripCost(newCost);
            setReservedCar(car);
            System.out.println("Car reserved successfully (Without discount coupon)");
            System.out.println("Car info: " + car);
        }
    }

    @Override
    public void display() {
        System.out.println("[Non-Subscriber Passengers] | Coupon = " + isDiscountCoupon());
        super.display();
    }

    public boolean isDiscountCoupon() {
        return discountCoupon;
    }

    public void setDiscountCoupon(boolean discountCoupon) {
        this.discountCoupon = discountCoupon;
    }
}
