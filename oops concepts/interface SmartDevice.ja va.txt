import java.util.Scanner;

interface SmartDevice {

    void turnOn();
    void turnOff();
}

class SmartLight implements SmartDevice {

    @Override
    public void turnOn() {
        System.out.println("Smart Light turned ON");
    }

    @Override
    public void turnOff() {
        System.out.println("Smart Light turned OFF");
    }
}

class SmartFan implements SmartDevice {

    @Override
    public void turnOn() {
        System.out.println("Smart Fan turned ON");
    }

    @Override
    public void turnOff() {
        System.out.println("Smart Fan turned OFF");
    }
}

public class SmartHomeSystem {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Choose Smart Device:");
        System.out.println("1. Smart Light");
        System.out.println("2. Smart Fan");
        System.out.print("Enter choice: ");
        int choice = sc.nextInt();

        SmartDevice device; 

        if (choice == 1) {
            device = new SmartLight();
        } else if (choice == 2) {
            device = new SmartFan();
        } else {
            System.out.println("Invalid device selection");
            sc.close();
            return;
        }

        System.out.println("\n--- Device Operations ---");
        device.turnOn();
        device.turnOff();
    }
}