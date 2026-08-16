package com.library.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import com.library.util.DBConnection;

public class ReportDAO {

    // ==========================================
    // 1. TOTAL BOOKS
    // ==========================================
    public int getTotalBooks() {

        String sql = "SELECT COUNT(*) FROM book";

        try {
            Connection connection = DBConnection.getConnection();
            PreparedStatement statement = connection.prepareStatement(sql);

            ResultSet resultSet = statement.executeQuery();

            if (resultSet.next()) {
                int total = resultSet.getInt(1);

                resultSet.close();
                statement.close();
                connection.close();

                return total;
            }

            resultSet.close();
            statement.close();
            connection.close();

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return 0;
    }


    // ==========================================
    // 2. AVAILABLE BOOKS
    // ==========================================
    public int getAvailableBooks() {

        String sql = "SELECT COALESCE(SUM(available_quantity), 0) FROM book";

        try {
            Connection connection = DBConnection.getConnection();
            PreparedStatement statement = connection.prepareStatement(sql);

            ResultSet resultSet = statement.executeQuery();

            if (resultSet.next()) {
                int available = resultSet.getInt(1);

                resultSet.close();
                statement.close();
                connection.close();

                return available;
            }

            resultSet.close();
            statement.close();
            connection.close();

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return 0;
    }


    // ==========================================
    // 3. TOTAL MEMBERS
    // ==========================================
    public int getTotalMembers() {

        String sql = "SELECT COUNT(*) FROM member";

        try {
            Connection connection = DBConnection.getConnection();
            PreparedStatement statement = connection.prepareStatement(sql);

            ResultSet resultSet = statement.executeQuery();

            if (resultSet.next()) {
                int total = resultSet.getInt(1);

                resultSet.close();
                statement.close();
                connection.close();

                return total;
            }

            resultSet.close();
            statement.close();
            connection.close();

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return 0;
    }


    // ==========================================
    // 4. TOTAL ISSUES
    // ==========================================
    public int getTotalIssues() {

        String sql = "SELECT COUNT(*) FROM issue";

        try {
            Connection connection = DBConnection.getConnection();
            PreparedStatement statement = connection.prepareStatement(sql);

            ResultSet resultSet = statement.executeQuery();

            if (resultSet.next()) {
                int total = resultSet.getInt(1);

                resultSet.close();
                statement.close();
                connection.close();

                return total;
            }

            resultSet.close();
            statement.close();
            connection.close();

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return 0;
    }


    // ==========================================
    // 5. CURRENTLY ISSUED BOOKS
    // ==========================================
    public int getCurrentlyIssuedBooks() {

        String sql = "SELECT COUNT(*) FROM issue "
                   + "WHERE return_date IS NULL";

        try {
            Connection connection = DBConnection.getConnection();
            PreparedStatement statement = connection.prepareStatement(sql);

            ResultSet resultSet = statement.executeQuery();

            if (resultSet.next()) {
                int total = resultSet.getInt(1);

                resultSet.close();
                statement.close();
                connection.close();

                return total;
            }

            resultSet.close();
            statement.close();
            connection.close();

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return 0;
    }


    // ==========================================
    // 6. RETURNED BOOKS
    // ==========================================
    public int getReturnedBooks() {

        String sql = "SELECT COUNT(*) FROM issue "
                   + "WHERE return_date IS NOT NULL";

        try {
            Connection connection = DBConnection.getConnection();
            PreparedStatement statement = connection.prepareStatement(sql);

            ResultSet resultSet = statement.executeQuery();

            if (resultSet.next()) {
                int total = resultSet.getInt(1);

                resultSet.close();
                statement.close();
                connection.close();

                return total;
            }

            resultSet.close();
            statement.close();
            connection.close();

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return 0;
    }


    // ==========================================
    // 7. TOTAL FINE
    // ==========================================
    public double getTotalFine() {

        String sql = "SELECT COALESCE(SUM(fine), 0) FROM issue";

        try {
            Connection connection = DBConnection.getConnection();
            PreparedStatement statement = connection.prepareStatement(sql);

            ResultSet resultSet = statement.executeQuery();

            if (resultSet.next()) {
                double fine = resultSet.getDouble(1);

                resultSet.close();
                statement.close();
                connection.close();

                return fine;
            }

            resultSet.close();
            statement.close();
            connection.close();

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return 0.0;
    }
}