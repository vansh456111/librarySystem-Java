package dao;

import database.DBConnection;
import models.Book;
import java.sql.*;
import java.util.*;

public class BookDAO {
    public void add(Book b) throws SQLException {
        String sql = "INSERT INTO books (title, author, isbn, category) VALUES (?, ?, ?, ?)";
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, b.getTitle());
            ps.setString(2, b.getAuthor());
            ps.setString(3, b.getIsbn());
            ps.setString(4, b.getCategory());
            ps.executeUpdate();
        }
    }

    public List<Book> listAll() throws SQLException {
        List<Book> list = new ArrayList<>();
        String sql = "SELECT * FROM books";
        try (Connection c = DBConnection.getConnection();
             Statement st = c.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                Book b = new Book(rs.getString("title"), rs.getString("author"),
                        rs.getString("isbn"), rs.getString("category"));
                b.setId(rs.getInt("id"));
                b.setIssued(rs.getBoolean("isIssued"));
                list.add(b);
            }
        }
        return list;
    }

    public Book findById(int id) throws SQLException {
        String sql = "SELECT * FROM books WHERE id=?";
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                Book b = new Book(rs.getString("title"), rs.getString("author"),
                        rs.getString("isbn"), rs.getString("category"));
                b.setId(rs.getInt("id"));
                b.setIssued(rs.getBoolean("isIssued"));
                return b;
            }
        }
        return null;
    }

    public void setIssuedFlag(int id, boolean flag) throws SQLException {
        String sql = "UPDATE books SET isIssued=? WHERE id=?";
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setBoolean(1, flag);
            ps.setInt(2, id);
            ps.executeUpdate();
        }
    }
    }
