package com.library.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import com.library.model.Admin;
import com.library.util.DBConnection;

public class AdminDAO {

    // ==========================================
    // ADMIN LOGIN
    // ==========================================
    public Admin login(String username, String password) {

        String sql = "SELECT * FROM admin "
                   + "WHERE username = ? AND password = ?";

        try {
            Connection connection = DBConnection.getConnection();

            PreparedStatement statement = connection.prepareStatement(sql);

            statement.setString(1, username);
            statement.setString(2, password);

            ResultSet resultSet = statement.executeQuery();

            if (resultSet.next()) {

                Admin admin = new Admin(
                        resultSet.getInt("admin_id"),
                        resultSet.getString("username"),
                        resultSet.getString("password")
                );

                resultSet.close();
                statement.close();
                connection.close();

                return admin;
            }

            resultSet.close();
            statement.close();
            connection.close();

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }
}