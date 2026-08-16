package com.library.controller;

import com.library.model.Admin;

public class TestAdminController {

    public static void main(String[] args) {

        AdminController controller = new AdminController();

        String username = "admin";
        String password = "admin123";

        Admin admin = controller.login(username, password);

        if (admin != null) {

            System.out.println("================================");
            System.out.println("       LOGIN SUCCESSFUL");
            System.out.println("================================");
            System.out.println("Welcome, " + admin.getUsername());
            System.out.println("Admin ID: " + admin.getAdminId());

        } else {

            System.out.println("================================");
            System.out.println("       LOGIN FAILED");
            System.out.println("================================");
            System.out.println("Invalid username or password.");
        }
    }
}