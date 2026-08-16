package com.library.dao;

import java.util.List;

import com.library.model.Member;

public class TestMemberDAO {

    public static void main(String[] args) {

        MemberDAO memberDAO = new MemberDAO();

        List<Member> members = memberDAO.getAllMembers();

        if (members.isEmpty()) {

            System.out.println("No members found.");

        } else {

            System.out.println("All Members:");
            System.out.println("---------------------------");

            for (Member member : members) {

                System.out.println("Member ID: " + member.getMemberId());
                System.out.println("Name: " + member.getName());
                System.out.println("Email: " + member.getEmail());
                System.out.println("Phone: " + member.getPhone());
                System.out.println("Address: " + member.getAddress());

                System.out.println("---------------------------");
            }
        }
    }
}