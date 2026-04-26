// Create a class named Vehicle
class Vehicle {

    // Declare two Private variables
    private String brand;
    private String color;

    // Create a public constructor that initializes these variables
    public Vehicle(String b, String c) {
        brand = b;
        color = c;
    }

    // Create a public method start() that match the sample input and output respectively
    public void start() {
        System.out.println("Vehicle Brand: " + brand);
        System.out.println("Vehicle Color: " + color);
        System.out.println("Vehicle is starting...");
        System.out.println();
    }
}

// creat another class name Main class with my ID
public class IT23047 {

    public static void main(String[] args) {

        // Check input size
        if (args.length < 4) {
            System.out.println("Please enter 4 arguments: brand1 color1 brand2 color2");
            return;
        }

        // First vehicle
        Vehicle v1 = new Vehicle(args[0], args[1]);
        v1.start();

        // Second vehicle
        Vehicle v2 = new Vehicle(args[2], args[3]);
        v2.start();
    }
}