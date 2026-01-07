import java.util.Scanner;

class Vehicle {

    String brand;
    int speed;

    void start() {
        System.out.println("Vehicle started");
    }

    void stop() {
        System.out.println("Vehicle stopped");
    }
}

class Car extends Vehicle {

    void openTrunk() {
        System.out.println("Car trunk opened");
    }
}

class Bike extends Vehicle {

    void kickStart() {
        System.out.println("Bike kick started");
    }
}

public class VehicleSystem {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Car car = new Car();

        System.out.println("Enter Car Details");
        System.out.print("Brand: ");
        car.brand = sc.nextLine();

        System.out.print("Speed: ");
        car.speed = sc.nextInt();

        sc.nextLine(); 

        System.out.println("\n--- Car Operations ---");
        System.out.println("Car Brand : " + car.brand);
        System.out.println("Car Speed : " + car.speed);
        car.start();       
        car.openTrunk();   
        car.stop();        

        System.out.println("\n----------------------------\n");

        Bike bike = new Bike();

        System.out.println("Enter Bike Details");
        System.out.print("Brand: ");
        bike.brand = sc.nextLine();

        System.out.print("Speed: ");
        bike.speed = sc.nextInt();

        System.out.println("\n--- Bike Operations ---");
        System.out.println("Bike Brand : " + bike.brand);
        System.out.println("Bike Speed : " + bike.speed);
        bike.start();       
        bike.kickStart();   
        bike.stop();        

        sc.close();
    }
}