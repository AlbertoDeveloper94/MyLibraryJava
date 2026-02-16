package org.example.Book;

import org.w3c.dom.Text;

public class Book {
    private String title;
    private String description;
    private String isbn;
    private String writer;
    private double price;

    public Book(String title, String description, String isbn, String writer, double price){
        this.title = title;
        this.description = description;
        this.isbn = isbn;
        this.writer = writer;
        this.price = price;

    }
    public String GetTitleBook(){
        return title;
    }
    public void SetTitleBook(String title){
        this.title = title;
    }
    public String GetDescriptionBook(){
        return description;
    }
    public void SetDescriptionBook(String description){
        this.description = description;
    }
    public String GetIsbnBook(){
        return isbn;
    }
    public void SetIsbnBook(String isbn){
        if(isbn.length() == 13){
            this.isbn = isbn;
        }
        if(isbn.length() != 13){
            System.out.println("El ISBN debe tener 13 caracteres");
        }
    }
    public String GetWriterBook(){
        return writer;
    }
    public void SetWriterBook(String writer){
        this.writer = writer;
    }
    public double GetPriceBook(){
        return price;
    }
    public void SetPriceBook(double price){
        this.price = price;
    }

}
