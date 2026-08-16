package com.library.view;

import java.util.Scanner;

public class LibraryView {

    private Scanner scanner;

    public LibraryView() {
        scanner = new Scanner(System.in);
    }

    // ==========================================
    // LOGIN SCREEN
    // ==========================================
    public String getUsername() {

        System.out.print("Enter Username: ");

        return scanner.nextLine();
    }

    public String getPassword() {

        System.out.print("Enter Password: ");

        return scanner.nextLine();
    }


    // ==========================================
    // MAIN MENU
    // ==========================================
    public void showMainMenu() {

        System.out.println();
        System.out.println("======================================");
        System.out.println("      LIBRARY MANAGEMENT SYSTEM");
        System.out.println("======================================");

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

    public void showMessage(String message) {

        System.out.println(message);
    }

    public Scanner getScanner() {

        return scanner;
    }
}