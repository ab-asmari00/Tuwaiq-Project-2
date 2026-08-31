import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        ArrayList<Route> routes = new ArrayList<>();
        ArrayList<Car> cars = new ArrayList<>();
        ArrayList<Passenger> passengers = new ArrayList<>();

        boolean stop = false;

        while (!stop) {

            System.out.println("╔═════════════════════════════════════╗");
            System.out.println("║      CAR RESERVATION SYSTEM         ║");
            System.out.println("╠═════════════════════════════════════╣");
            System.out.printf("║ %-35s ║%n", "1. Add a Route");
            System.out.printf("║ %-35s ║%n", "2. Add a Car");
            System.out.printf("║ %-35s ║%n", "3. Register a Passenger");
            System.out.printf("║ %-35s ║%n", "4. View Routes");
            System.out.printf("║ %-35s ║%n", "5. View Cars");
            System.out.printf("║ %-35s ║%n", "6. View Passengers");
            System.out.printf("║ %-35s ║%n", "7. Exit");
            System.out.println("╚═════════════════════════════════════╝");
            System.out.print("Choose option: ");

            int option = input.nextInt();
            input.nextLine();

            switch (option) {

                case 1: {
                    System.out.print("Enter pick-up address: ");
                    String pickUp = input.nextLine();

                    System.out.print("Enter destination address: ");
                    String destination = input.nextLine();

                    System.out.print("Enter price: ");
                    double price = input.nextDouble();
                    input.nextLine();

                    routes.add(new Route(pickUp, destination, price));
                    System.out.println("Route added successfully.");
                    break;
                }

                case 2: {
                    if (routes.isEmpty()) {
                        System.out.println("No routes available. Please add a route first.");
                        break;
                    }

                    System.out.println("Available routes:");
                    for (int i = 0; i < routes.size(); i++)
                        System.out.println(i + " - " + routes.get(i));

                    System.out.print("Select route index: ");
                    int routeIndex = input.nextInt();
                    input.nextLine();

                    if (routeIndex < 0 || routeIndex >= routes.size()) {
                        System.out.println("Invalid route index.");
                        break;
                    }

                    System.out.print("Enter car code: ");
                    String code = input.nextLine();

                    System.out.print("Enter max capacity: ");
                    int maxCapacity = input.nextInt();
                    input.nextLine();

                    try {
                        Car car = new Car(code, routes.get(routeIndex), maxCapacity);
                        cars.add(car);
                        System.out.println("Car added successfully.");
                    } catch (Exception e) {
                        System.out.println(e.getMessage());
                    }
                    break;
                }

                case 3: {
                    if (cars.isEmpty()) {
                        System.out.println("No cars available. Please add a car first.");
                        break;
                    }

                    System.out.println("Available cars:");
                    for (int i = 0; i < cars.size(); i++)
                        System.out.println(i + " - " + cars.get(i));

                    System.out.print("Select car index: ");
                    int carIndex = input.nextInt();
                    input.nextLine();

                    if (carIndex < 0 || carIndex >= cars.size()) {
                        System.out.println("Invalid car index.");
                        break;
                    }

                    Car selectedCar = cars.get(carIndex);

                    System.out.print("Enter passenger name: ");
                    String name = input.nextLine();

                    System.out.print("Enter passenger ID: ");
                    String id = input.nextLine();

                    System.out.print("Is passenger a subscriber? (yes/no): ");
                    boolean isSubscriber = input.nextLine().equalsIgnoreCase("yes");

                    Passenger passenger;

                    if (isSubscriber) {
                        passenger = new SubscriberPassengers(name, id, selectedCar);
                    } else {
                        System.out.print("Does passenger have a discount coupon? (yes/no): ");
                        boolean hasCoupon = input.nextLine().equalsIgnoreCase("yes");
                        passenger = new NonSubscriberPassengers(name, id, selectedCar, hasCoupon);
                    }

                    try {
                        passenger.reserveCar(selectedCar);
                        passengers.add(passenger);
                        System.out.println("Passenger registered and reserved successfully.");
                    } catch (Exception e) {
                        System.out.println(e.getMessage());
                    }
                    break;
                }

                case 4:
                    if (routes.isEmpty())
                        System.out.println("No routes to display.");
                    else
                        for (Route route : routes)
                            System.out.println(route);
                    break;

                case 5:
                    if (cars.isEmpty())
                        System.out.println("No cars to display.");
                    else
                        for (Car car : cars)
                            System.out.println(car);
                    break;

                case 6:
                    if (passengers.isEmpty())
                        System.out.println("No passengers to display.");
                    else
                        for (Passenger passenger : passengers)
                            passenger.display();
                    break;

                case 7:
                    stop = true;
                    System.out.println("Exiting system");
                    break;

                default:
                    System.out.println("Wrong input, try again");
            }

            System.out.println();
        }
    }
}