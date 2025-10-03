package com.pluralsight;

public class Book {
    private final int id;
    private final String isbn;
    private final String title;


    private boolean isCheckedOut;
    private String checkOutTo;

    public Book(int id, String isbn, String title){
     this.id = id;
     this.isbn = isbn;
     this.title = title;
     this.isCheckedOut = false;
     this.checkOutTo = "";
    }

    public void checkOut(String name){

        if (isCheckedOut){
            throw  new IllegalStateException("Book is already checked out.");
        }
        if (name == null || name.trim().isEmpty()){
            throw new IllegalArgumentException("Name cannot be empty.");
        }
        isCheckedOut = true;
        checkOutTo = name.trim();
    }

    public void checkIn() {
        isCheckedOut = false;
        checkOutTo = "";
    }

    public int getId() {
        return id;
    }

    public String getIsbn() {
        return isbn;
    }

    public String getTitle() {
        return title;
    }

    public boolean isCheckedOut() {
        return isCheckedOut;
    }

    public String getCheckOutTo() {
        return checkOutTo;
    }
}
