package org.example;

public class EBook extends Book {

    public EBook(int id, String title, String author) {
        super(id, title, author);
    }

    @Override
    public void displayBookType() {
        System.out.println("Type: Printed Book");
    }
}