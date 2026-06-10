package org.example;
public abstract class Book {
    private int id;
    private String name;
    private String author;
    private boolean isIssue;

    public Book(int id, String name, String author) {
        this.id = id;
        this.name = name;
        this.author = author;
        this.isIssue = false;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public boolean getIsIssue() {
        return isIssue;
    }

    public void setIsIssue(boolean isIssue) {
        this.isIssue = isIssue;
    }
    public abstract void displayBookType();

    public void displayBookInfo() {
        System.out.println("Book ID : " + id);
        System.out.println("Book Name : " + name);
        System.out.println("Book Author : " + author);
        System.out.println("Book Status : " + (isIssue ? "Issued" : "Available"));
    }
}