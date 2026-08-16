package com.library.dao;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.library.model.Issue;
import com.library.util.DBConnection;

public class IssueDAO {

    // ==========================================
    // 1. ISSUE BOOK
    // ==========================================
    public boolean issueBook(Issue issue) {

        String checkSql = "SELECT available_quantity FROM book WHERE book_id = ?";

        String insertSql = "INSERT INTO issue "
                         + "(book_id, member_id, issue_date, due_date) "
                         + "VALUES (?, ?, ?, ?)";

        String updateBookSql = "UPDATE book "
                             + "SET available_quantity = available_quantity - 1 "
                             + "WHERE book_id = ?";

        Connection connection = null;

        try {
            connection = DBConnection.getConnection();

            // Check book availability
            PreparedStatement checkStatement =
                    connection.prepareStatement(checkSql);

            checkStatement.setInt(1, issue.getBookId());

            ResultSet resultSet = checkStatement.executeQuery();

            if (!resultSet.next()) {
                System.out.println("Book not found.");
                return false;
            }

            int availableQuantity =
                    resultSet.getInt("available_quantity");

            resultSet.close();
            checkStatement.close();

            if (availableQuantity <= 0) {
                System.out.println("Book is not available.");
                return false;
            }

            // Insert issue record
            PreparedStatement insertStatement =
                    connection.prepareStatement(insertSql);

            insertStatement.setInt(1, issue.getBookId());
            insertStatement.setInt(2, issue.getMemberId());
            insertStatement.setDate(3, issue.getIssueDate());
            insertStatement.setDate(4, issue.getDueDate());

            int issueRows = insertStatement.executeUpdate();

            insertStatement.close();

            // Reduce available quantity
            PreparedStatement updateStatement =
                    connection.prepareStatement(updateBookSql);

            updateStatement.setInt(1, issue.getBookId());

            int bookRows = updateStatement.executeUpdate();

            updateStatement.close();
            connection.close();

            return issueRows > 0 && bookRows > 0;

        } catch (SQLException e) {
            e.printStackTrace();

            try {
                if (connection != null) {
                    connection.close();
                }
            } catch (SQLException ex) {
                ex.printStackTrace();
            }

            return false;
        }
    }


    // ==========================================
    // 2. VIEW ALL ISSUED BOOKS
    // ==========================================
    public List<Issue> getAllIssues() {

        List<Issue> issues = new ArrayList<>();

        String sql = "SELECT * FROM issue";

        try {
            Connection connection = DBConnection.getConnection();

            PreparedStatement statement =
                    connection.prepareStatement(sql);

            ResultSet resultSet = statement.executeQuery();

            while (resultSet.next()) {

                Issue issue = new Issue(
                        resultSet.getInt("issue_id"),
                        resultSet.getInt("book_id"),
                        resultSet.getInt("member_id"),
                        resultSet.getDate("issue_date"),
                        resultSet.getDate("due_date"),
                        resultSet.getDate("return_date"),
                        resultSet.getDouble("fine")
                );

                issues.add(issue);
            }

            resultSet.close();
            statement.close();
            connection.close();

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return issues;
    }
 // ==========================================
 // 3. RETURN BOOK + FINE CALCULATION
 // ==========================================
 public boolean returnBook(int issueId, Date returnDate) {

     String selectSql = "SELECT book_id, due_date FROM issue "
                      + "WHERE issue_id = ? AND return_date IS NULL";

     String updateIssueSql = "UPDATE issue SET "
                           + "return_date = ?, "
                           + "fine = ? "
                           + "WHERE issue_id = ?";

     String updateBookSql = "UPDATE book "
                          + "SET available_quantity = available_quantity + 1 "
                          + "WHERE book_id = ?";

     Connection connection = null;

     try {
         connection = DBConnection.getConnection();

         // Find the issue
         PreparedStatement selectStatement =
                 connection.prepareStatement(selectSql);

         selectStatement.setInt(1, issueId);

         ResultSet resultSet = selectStatement.executeQuery();

         if (!resultSet.next()) {
             System.out.println("Issue not found or book already returned.");
             return false;
         }

         int bookId = resultSet.getInt("book_id");
         Date dueDate = resultSet.getDate("due_date");

         resultSet.close();
         selectStatement.close();

         // Calculate late days
         long difference =
                 returnDate.getTime() - dueDate.getTime();

         long lateDays = difference / (1000 * 60 * 60 * 24);

         if (lateDays < 0) {
             lateDays = 0;
         }

         // Fine = ₹5 per late day
         double fine = lateDays * 5.0;

         // Update issue record
         PreparedStatement updateIssueStatement =
                 connection.prepareStatement(updateIssueSql);

         updateIssueStatement.setDate(1, returnDate);
         updateIssueStatement.setDouble(2, fine);
         updateIssueStatement.setInt(3, issueId);

         int issueRows = updateIssueStatement.executeUpdate();

         updateIssueStatement.close();

         // Increase available quantity
         PreparedStatement updateBookStatement =
                 connection.prepareStatement(updateBookSql);

         updateBookStatement.setInt(1, bookId);

         int bookRows = updateBookStatement.executeUpdate();

         updateBookStatement.close();
         connection.close();

         System.out.println("Late Days: " + lateDays);
         System.out.println("Fine: ₹" + fine);

         return issueRows > 0 && bookRows > 0;

     } catch (SQLException e) {
         e.printStackTrace();

         try {
             if (connection != null) {
                 connection.close();
             }
         } catch (SQLException ex) {
             ex.printStackTrace();
         }

         return false;
     }
 }
}