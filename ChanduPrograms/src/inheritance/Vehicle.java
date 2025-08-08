package inheritance;

public class Vehicle {

    public  static void main(String[] args) {
        VehicleA b2 = new Bike();
        b2.run();
    }

}

class VehicleA {
    void run() {
        System.out.println("vehicle is running");

    }
}

    class Bike extends VehicleA {
        void run() {
            System.out.println("bike is running");

        }

    }



