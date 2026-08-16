package com.library.dao;

import com.library.model.Admin;

public class TestAdminDAO {

    public static void main(String[] args) {

        AdminDAO adminDAO = new AdminDAO();

        String username = "admin";
        String password = "admin123";

        Admin admin = adminDAO.login(username, password);

        if (admin != null) {

            System.out.println("Login successful!");
            System.out.println("Admin ID: " + admin.getAdminId());
            System.out.println("Username: " + admin.getUsername());

        } else {

            System.out.println("Invalid username or password.");
        }
    }
}