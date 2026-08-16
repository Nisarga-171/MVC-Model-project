package com.library.view;

import java.util.Scanner;

public class DashboardView {

    private Scanner scanner;

    public DashboardView(Scanner scanner) {
        this.scanner = scanner;
    }

    // ==========================================
    // SHOW DASHBOARD
    // ==========================================
    public void showDashboard(String username) {

        System.out.println();
        System.out.println("======================================");
        System.out.println("       LIBRARY MANAGEMENT SYSTEM");
        System.out.println("======================================");
        System.out.println("Welcome, " + username + "!");
        System.out.println();
        System.out.println("1. Book Management");
        System.out.println("2. Member Management");
        System.out.println("3. Issue Book");
        System.out.println("4. Return Book");
        System.out.println("5. Reports");
        System.out.println("6. Logout");
        System.out.println("======================================");
        System.out.print("Enter your choice: ");
    }

    public int getChoice() {
        return scanner.nextInt();
    }
}