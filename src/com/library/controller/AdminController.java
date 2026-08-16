package com.library.controller;

import com.library.dao.AdminDAO;
import com.library.model.Admin;

public class AdminController {

    private AdminDAO adminDAO;

    // Constructor
    public AdminController() {
        adminDAO = new AdminDAO();
    }

    // ==========================================
    // ADMIN LOGIN
    // ==========================================
    public Admin login(String username, String password) {

        return adminDAO.login(username, password);
    }
}