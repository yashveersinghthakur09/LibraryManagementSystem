
package com.Library.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;

import com.Library.model.Book;
import com.Library.util.DatabaseConnection;
import java.util.List;
import java.util.ArrayList;
//import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class BookDAO {
	

    public boolean addBook(Book book) {

        String sql = "INSERT INTO books "
                + "(title, author, category, quantity, available) "
                + "VALUES (?, ?, ?, ?, ?)";

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, book.getTitle());
            ps.setString(2, book.getAuthor());
            ps.setString(3, book.getCategory());
            ps.setInt(4, book.getQuantity());
            ps.setInt(5, book.getAvailable());

            int rows = ps.executeUpdate();

            return rows > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }
}
