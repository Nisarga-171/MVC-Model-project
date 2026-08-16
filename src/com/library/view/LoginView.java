package com.library.view;

import java.util.Scanner;

public class LoginView {

    private Scanner scanner;

    public LoginView() {
        scanner = new Scanner(System.in);
    }

    // ==========================================
    // GET USERNAME
    // ==========================================
    public String getUsername() {

        System.out.print("Enter Username: ");

        return scanner.nextLine();
    }

    // ==========================================
    // GET PASSWORD
    // ==========================================
    public String getPassword() {

        System.out.print("Enter Password: ");

        return scanner.nextLine();
    }

    // ==========================================
    // SUCCESS MESSAGE
    // ==========================================
    public void showLoginSuccess(String username) {

        System.out.println();
        System.out.println("======================================");
        System.out.println("         LOGIN SUCCESSFUL");
        System.out.println("======================================");
        System.out.println("Welcome, " + username + "!");
    }

    // ==========================================
    // FAILURE MESSAGE
    // ==========================================
    public void showLoginFailed() {

        System.out.println();
        System.out.println("======================================");
        System.out.println("          LOGIN FAILED");
        System.out.println("======================================");
        System.out.println("Invalid username or password.");
    }
}