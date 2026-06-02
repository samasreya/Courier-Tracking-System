package Courier_Tracking_System;

import java.util.ArrayList;

public class ReportService {

    public void generateReport(ArrayList<Courier> couriers) {

        int delivered = 0;
        int pending = 0;

        for (Courier c : couriers) {

            if (c.getStatus().equalsIgnoreCase("Delivered")) {

                delivered++;

            } else {

                pending++;
            }
        }

        System.out.println("\n===== REPORT =====");

        System.out.println("Total Couriers : " +
                couriers.size());

        System.out.println("Delivered : " +
                delivered);

        System.out.println("Pending : " +
                pending);
    }
}
