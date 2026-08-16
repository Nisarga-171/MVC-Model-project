package com.library.controller;

import java.util.List;

import com.library.dao.MemberDAO;
import com.library.model.Member;

public class MemberController {

    private MemberDAO memberDAO;

    public MemberController() {
        memberDAO = new MemberDAO();
    }

    public boolean addMember(Member member) {
        return memberDAO.addMember(member);
    }

    public List<Member> getAllMembers() {
        return memberDAO.getAllMembers();
    }

    public boolean updateMember(Member member) {
        return memberDAO.updateMember(member);
    }

    public boolean deleteMember(int memberId) {
        return memberDAO.deleteMember(memberId);
    }

    public List<Member> searchMembers(String name) {
        return memberDAO.searchMembers(name);
    }
}