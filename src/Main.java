//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import dao.BookDAO;
import model.Book;
import util.*;
import java.sql.*;

public class Main {

    public static void main(String[] args)throws SQLException {


        Book book = new Book(0, "Java Basics", "James", 5);

        BookDAO dao = new BookDAO();

        dao.addBook(book);
    }
}