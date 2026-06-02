package Courier_Tracking_System;

import java.util.ArrayList;
import java.util.Scanner;

public class CourierService implements CourierOperations {

    ArrayList<Courier> courierList = new ArrayList<>();
    Scanner sc = new Scanner(System.in);

    @Override
    public void addCourier() {

        System.out.print("Courier ID : ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Sender Name : ");
        String sender = sc.nextLine();

        System.out.print("Receiver Name : ");
        String receiver = sc.nextLine();

        System.out.print("Contact Number : ");
        String contact = sc.nextLine();

        System.out.print("Source : ");
        String source = sc.nextLine();

        System.out.print("Destination : ");
        String destination = sc.nextLine();

        Courier courier = new Courier(
                id,
                sender,
                receiver,
                contact,
                source,
                destination,
                "Booked"
        );

        courierList.add(courier);

        System.out.println("Courier Added Successfully");
    }

    @Override
    public void updateCourier() {

        System.out.print("Enter Courier ID : ");
        int id = sc.nextInt();

        for (Courier c : courierList) {

            if (c.getCourierId() == id) {

                sc.nextLine();

                System.out.print("New Status : ");
                String status = sc.nextLine();

                c.setStatus(status);

                System.out.println("Status Updated");
                return;
            }
        }

        System.out.println("Courier Not Found");
    }

    @Override
    public void deleteCourier() {

        System.out.print("Enter Courier ID : ");
        int id = sc.nextInt();

        for (Courier c : courierList) {

            if (c.getCourierId() == id) {

                courierList.remove(c);

                System.out.println("Courier Deleted");

                return;
            }
        }

        System.out.println("Courier Not Found");
    }

    @Override
    public void searchCourier() {

        System.out.print("Enter Courier ID : ");
        int id = sc.nextInt();

        for (Courier c : courierList) {

            if (c.getCourierId() == id) {

                System.out.println(c);

                return;
            }
        }

        System.out.println("Courier Not Found");
    }

    @Override
    public void viewAllCouriers() {

        if (courierList.isEmpty()) {

            System.out.println("No Couriers Available");

            return;
        }

        for (Courier c : courierList) {

            System.out.println(c);
        }
    }

    public ArrayList<Courier> getCourierList() {

        return courierList;
    }
}
