package Courier_Tracking_System;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        CourierService courierService =
                new CourierService();

        UserService userService =
                new UserService();

        ReportService reportService =
                new ReportService();

        FileManager fileManager =
                new FileManager();

        int choice;

        do {

            System.out.println("\n===== COURIER TRACKING SYSTEM =====");

            System.out.println("1. Register User");
            System.out.println("2. Login User");
            System.out.println("3. Add Courier");
            System.out.println("4. Update Courier");
            System.out.println("5. Delete Courier");
            System.out.println("6. Search Courier");
            System.out.println("7. View All Couriers");
            System.out.println("8. Generate Report");
            System.out.println("9. Save Data");
            System.out.println("10. Exit");

            System.out.print("Enter Choice : ");

            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    userService.registerUser();
                    break;

                case 2:

                    if (userService.loginUser()) {

                        System.out.println("Login Successful");

                    } else {

                        System.out.println("Invalid Credentials");
                    }

                    break;

                case 3:
                    courierService.addCourier();
                    break;

                case 4:
                    courierService.updateCourier();
                    break;

                case 5:
                    courierService.deleteCourier();
                    break;

                case 6:
                    courierService.searchCourier();
                    break;

                case 7:
                    courierService.viewAllCouriers();
                    break;

                case 8:
                    reportService.generateReport(
                            courierService.getCourierList());
                    break;

                case 9:
                    fileManager.saveData(
                            courierService.getCourierList());
                    break;

                case 10:
                    System.out.println("Thank You");
                    break;

                default:
                    System.out.println("Invalid Choice");
            }

        } while (choice != 10);
    }
}
