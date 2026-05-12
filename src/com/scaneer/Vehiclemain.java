package com.scaneer;
import java.util.Scanner;


abstract class Vehicle {

    private String ownerName;
    private String vehicleNumber;
    private String vehicleType;

    Vehicle(String ownerName, String vehicleNumber, String vehicleType) {
        this.ownerName = ownerName;
        this.vehicleNumber = vehicleNumber;
        this.vehicleType = vehicleType;
    }

    public String getOwnerName() {
        return ownerName;
    }

    public String getVehicleNumber() {
        return vehicleNumber;
    }

    public String getVehicleType() {
        return vehicleType;
    }

    public void setOwnerName(String ownerName) {
        this.ownerName = ownerName;
    }

    public void setVehicleNumber(String vehicleNumber) {
        this.vehicleNumber = vehicleNumber;
    }

    public void setVehicleType(String vehicleType) {
        this.vehicleType = vehicleType;
    }

    abstract void displayProfile();
}
 
interface ServiceOperations {
    void updateServiceCategory(String category);
    void updateServiceCenter(String center);
}

class ServiceVehicle extends Vehicle implements ServiceOperations {

    private String serviceCenter;
    private String serviceCategory;

  
    ServiceVehicle(String ownerName, String vehicleNumber, String vehicleType, String serviceCenter, String serviceCategory) {

        super(ownerName, vehicleNumber, vehicleType);
        this.serviceCenter = serviceCenter;
        this.serviceCategory = serviceCategory;
    }

    public void updateServiceCategory(String category) {
        serviceCategory = category;
        System.out.println("Service Category Updated Successfully");
    }

    public void updateServiceCenter(String center) {
        serviceCenter = center;
        System.out.println("Service Center Updated Successfully");
    }
    
    @Override
    void displayProfile() {
        System.out.println("\nVehicle Details");
        System.out.println("--------------------------------");
        System.out.println("Owner Name : " + getOwnerName());
        System.out.println("Vehicle Number : " + getVehicleNumber());
        System.out.println("Vehicle Type : " + getVehicleType());
        System.out.println("Service Center : " + serviceCenter);
        System.out.println("Service Category : " + serviceCategory);
    }
}

public class Vehiclemain {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Owner Name: ");
        String ownerName = sc.nextLine();

        System.out.print("Enter Vehicle Number: ");
        String vehicleNumber = sc.nextLine();

        System.out.print("Enter Vehicle Type: ");
        String vehicleType = sc.nextLine();

        System.out.print("Enter Service Center Name: ");
        String serviceCenter = sc.nextLine();

        System.out.print("Enter Service Category: ");
        String serviceCategory = sc.nextLine();

        Vehicle vehicle = new ServiceVehicle(ownerName, vehicleNumber, vehicleType, serviceCenter, serviceCategory);

        System.out.println("\nVehicle Profile Created Successfully");

        int choice;

        do {
            System.out.println("\n--- Vehicle Service Menu ---");
            System.out.println("1. Update Service Category");
            System.out.println("2. Update Service Center");
            System.out.println("3. View Profile");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");

            choice = sc.nextInt();
            sc.nextLine();

            ServiceVehicle sv = (ServiceVehicle) vehicle;

            switch (choice) {

                case 1:
                    System.out.print("Enter New Service Category: ");
                    String newCategory = sc.nextLine();
                    sv.updateServiceCategory(newCategory);
                    break;

                case 2:
                    System.out.print("Enter New Service Center: ");
                    String newCenter = sc.nextLine();
                    sv.updateServiceCenter(newCenter);
                    break;

                case 3:
                    vehicle.displayProfile();
                    break;

                case 4:
                    System.out.println("Program Ended");
                    break;

                default:
                    System.out.println("Invalid Choice");
            }

        } while (choice != 4);

        sc.close();
    }
}

