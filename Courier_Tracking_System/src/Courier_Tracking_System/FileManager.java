package Courier_Tracking_System;

import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

public class FileManager {

    public void saveData(ArrayList<Courier> list) {

        try {

            FileWriter fw =
                    new FileWriter("couriers.txt");

            for (Courier c : list) {

                fw.write(c.toString());

                fw.write("\n----------------\n");
            }

            fw.close();

            System.out.println("Data Saved");

        } catch (IOException e) {

            System.out.println("File Error");
        }
    }
}
