package Courier_Tracking_System;

import java.util.ArrayList;
import java.util.Scanner;

public class UserService {

    ArrayList<User> users = new ArrayList<>();
    Scanner sc = new Scanner(System.in);

    public void registerUser() {

        System.out.print("Username : ");
        String username = sc.next();

        System.out.print("Password : ");
        String password = sc.next();

        users.add(new User(username, password));

        System.out.println("Registration Successful");
    }

    public boolean loginUser() {

        System.out.print("Username : ");
        String username = sc.next();

        System.out.print("Password : ");
        String password = sc.next();

        for (User user : users) {

            if (user.getUsername().equals(username)
                    && user.getPassword().equals(password)) {

                return true;
            }
        }

        return false;
    }
}
