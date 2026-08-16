package com.library.view;

import java.util.List;
import java.util.Scanner;

import com.library.model.Member;

public class MemberView {

    private Scanner scanner;

    public MemberView(Scanner scanner) {
        this.scanner = scanner;
    }

    // ==========================================
    // MEMBER MENU
    // ==========================================
    public void showMemberMenu() {

        System.out.println();
        System.out.println("======================================");
        System.out.println("        MEMBER MANAGEMENT");
        System.out.println("======================================");
        System.out.println("1. Add Member");
        System.out.println("2. View All Members");
        System.out.println("3. Update Member");
        System.out.println("4. Delete Member");
        System.out.println("5. Search Member");
        System.out.println("6. Back");
        System.out.println("======================================");
        System.out.print("Enter your choice: ");
    }

    public int getMenuChoice() {
        return scanner.nextInt();
    }

    // ==========================================
    // ADD MEMBER
    // ==========================================
    public Member getMemberDetails() {

        scanner.nextLine();

        System.out.print("Enter Name: ");
        String name = scanner.nextLine();

        System.out.print("Enter Email: ");
        String email = scanner.nextLine();

        System.out.print("Enter Phone: ");
        String phone = scanner.nextLine();

        System.out.print("Enter Address: ");
        String address = scanner.nextLine();

        return new Member(
                0,
                name,
                email,
                phone,
                address
        );
    }

    // ==========================================
    // GET MEMBER ID
    // ==========================================
    public int getMemberId() {

        System.out.print("Enter Member ID: ");

        return scanner.nextInt();
    }

    // ==========================================
    // UPDATE MEMBER
    // ==========================================
    public Member getUpdatedMember(int memberId) {

        scanner.nextLine();

        System.out.print("Enter New Name: ");
        String name = scanner.nextLine();

        System.out.print("Enter New Email: ");
        String email = scanner.nextLine();

        System.out.print("Enter New Phone: ");
        String phone = scanner.nextLine();

        System.out.print("Enter New Address: ");
        String address = scanner.nextLine();

        return new Member(
                memberId,
                name,
                email,
                phone,
                address
        );
    }

    // ==========================================
    // SEARCH MEMBER
    // ==========================================
    public String getSearchName() {

        scanner.nextLine();

        System.out.print("Enter name to search: ");

        return scanner.nextLine();
    }

    // ==========================================
    // DISPLAY MEMBERS
    // ==========================================
    public void showMembers(List<Member> members) {

        System.out.println();
        System.out.println("======================================");
        System.out.println("             MEMBER LIST");
        System.out.println("======================================");

        if (members == null || members.isEmpty()) {

            System.out.println("No members found.");
            System.out.println("======================================");
            return;
        }

        for (Member member : members) {

            System.out.println("Member ID : " + member.getMemberId());
            System.out.println("Name      : " + member.getName());
            System.out.println("Email     : " + member.getEmail());
            System.out.println("Phone     : " + member.getPhone());
            System.out.println("Address   : " + member.getAddress());

            System.out.println("--------------------------------------");
        }

        System.out.println("======================================");
    }

    public void showMessage(String message) {
        System.out.println(message);
    }
}