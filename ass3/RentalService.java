//q.1


package ass3;
abstract class Vehicle {
    String brand, model;
    double rentPerDay;

    Vehicle(String brand, String model, double rentPerDay) {
        this.brand = brand;
        this.model = model;
        this.rentPerDay = rentPerDay;
    }

    abstract double calculateRent(int days);
}

class Car extends Vehicle {
    double insuranceCharge = 500;

    Car(String brand, String model, double rentPerDay) {
        super(brand, model, rentPerDay);
    }

    double calculateRent(int days) {
        return (rentPerDay * days) + insuranceCharge;
    }
}

class Bike extends Vehicle {
    double helmetCharge = 100;

    Bike(String brand, String model, double rentPerDay) {
        super(brand, model, rentPerDay);
    }

    double calculateRent(int days) {
        return (rentPerDay * days) + helmetCharge;
    }
}

public class RentalService {
    public static void main(String[] args) {
        Vehicle v1 = new Car("Toyota", "Camry", 1500);
        Vehicle v2 = new Bike("Honda", "CBR", 500);

        System.out.println("Car Rent: ₹" + v1.calculateRent(3));
        System.out.println("Bike Rent: ₹" + v2.calculateRent(3));
    }
}