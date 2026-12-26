package dao;


import model.Book;

import util.DBConnection;
import java.sql.*;


public class BookDAO{
    public boolean addBook(Book book) throws SQLException{
        String insertSql = "INSERT INTO books (title, author, quantity)" +
                "VALUES (?, ?, ?)";

        try(Connection con = DBConnection.getConnection();
            PreparedStatement pstmt = con.prepareStatement(insertSql);) {


            pstmt.setString(1, book.getTitle());
            pstmt.setString(2, book.getAuthor());
            pstmt.setInt(3, book.getQuantity());

            int rows = pstmt.executeUpdate();


            System.out.println("Succefully Insert");
            return rows >0;
        }

    }
}