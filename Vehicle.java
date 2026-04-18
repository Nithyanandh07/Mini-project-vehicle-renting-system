package hello;
import java.util.*;

class Vehicle {

    String name;
    String type;
    double hourlyRate;
    double perKmRate;
    boolean available;

    // Constructor
    Vehicle(String name, String type, double hourlyRate, double perKmRate) {
        this.name = name;
        this.type = type;
        this.hourlyRate = hourlyRate;
        this.perKmRate = perKmRate;
        this.available = true;
    }

    // Display method (cleaned)
    void display(int index) {
        System.out.println((index + 1) + ". " + name + " ₹"
                + hourlyRate + "/hr + ₹" + perKmRate + "/km");
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Vehicle[] v = new Vehicle[5];

        v[0] = new Vehicle("Electric Scooter", "EV", 50, 5);
        v[1] = new Vehicle("Electric Car", "EV", 150, 10);
        v[2] = new Vehicle("Petrol Bike", "Fuel", 80, 6);
        v[3] = new Vehicle("Diesel Car", "Fuel", 200, 12);
        v[4] = new Vehicle("Auto Rickshaw", "Fuel", 100, 8);

        double totalRevenue = 0;
        int choice;

        do {
            System.out.println("\n===== VEHICLE RENTAL SYSTEM =====");
            System.out.println("1. View Vehicles");
            System.out.println("2. Rent Vehicle");
            System.out.println("3. Return Vehicle");
            System.out.println("4. View Revenue");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");

            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.println("\n--- Vehicle List ---");
                    for (int i = 0; i < v.length; i++) {
                        v[i].display(i);
                    }
                    break;

                case 2:
                    sc.nextLine();

                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Age: ");
                    int age = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Aadhar (yes/no): ");
                    String ad = sc.nextLine();

                    System.out.print("License (yes/no): ");
                    String li = sc.nextLine();

                    if (!ad.equalsIgnoreCase("yes") || !li.equalsIgnoreCase("yes")) {
                        System.out.println("❌ Documents required!");
                        break;
                    }

                    // Show vehicles
                    for (int i = 0; i < v.length; i++) {
                        v[i].display(i);
                    }

                    System.out.print("Select vehicle: ");
                    int ch = sc.nextInt() - 1;

                    if (ch < 0 || ch >= v.length || !v[ch].available) {
                        System.out.println("❌ Not available!");
                        break;
                    }

                    // Age check (still works internally)
                    if (v[ch].type.equals("EV") && age < 16) {
                        System.out.println("❌ Minimum age 16 for EV");
                        break;
                    }

                    if (v[ch].type.equals("Fuel") && age < 18) {
                        System.out.println("❌ Minimum age 18 for Fuel");
                        break;
                    }

                    System.out.print("Enter hours: ");
                    int h = sc.nextInt();

                    System.out.print("Enter km: ");
                    double km = sc.nextDouble();
                    sc.nextLine();

                    System.out.print("Need driver? (yes/no): ");
                    String driver = sc.nextLine();

                    System.out.print("Night ride? (yes/no): ");
                    String night = sc.nextLine();

                    double total = (h * v[ch].hourlyRate) + (km * v[ch].perKmRate);

                    if (driver.equalsIgnoreCase("yes")) {
                        total += h * 100;
                    }

                    if (night.equalsIgnoreCase("yes")) {
                        total += total * 0.2;
                    }

                    total += total * 0.05;

                    totalRevenue += total;
                    v[ch].available = false;

                    System.out.println("\n===== BILL =====");
                    System.out.println("Name: " + name);
                    System.out.println("Vehicle: " + v[ch].name);
                    System.out.println("Total: ₹" + total);
                    System.out.println("✅ Booked!");

                    break;

                case 3:
                    System.out.print("Enter vehicle number to return: ");
                    int r = sc.nextInt() - 1;

                    if (r >= 0 && r < v.length && !v[r].available) {
                        v[r].available = true;
                        System.out.println("✅ Vehicle Returned");

                        System.out.print("Rate (1-5): ");
                        int rate = sc.nextInt();
                        System.out.println("⭐ Rating: " + rate);
                    } else {
                        System.out.println("❌ Invalid!");
                    }
                    break;

                case 4:
                    System.out.println("Total Revenue: ₹" + totalRevenue);
                    break;

                case 5:
                    System.out.println("Thank you!");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 5);
    }
}