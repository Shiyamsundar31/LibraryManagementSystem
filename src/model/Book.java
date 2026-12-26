package model;

public class Book {

    private int bookId;
    private String title;
    private String author;
    private int quantity;

    public Book(int bookId,String title, String author, int quantity)
    {
        this.bookId = bookId;
        this.title = title;
        this.author =  author;
        this.quantity = quantity;
    }
    public Book()
    {

    }
    //Book Id -> getter and setter method
    public int getBookId() {
        return bookId;
    }

    public void setBookId(int bookId) {
        this.bookId = bookId;
    }

    //Author  -> getter and setter method
    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    //Tittle -> getter and setter method
    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    //Quantity -> getter and setter method
    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }
}
