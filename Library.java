package org.example;

public class Library {

    private Book[] books = new Book[100];
    private int count = 0;

    public void addBook(Book book) {
        if (count < books.length) {
            books[count] = book;
            count++;
            System.out.println("Book Added Successfully.");
        } else {
            System.out.println("Library is Full.");
        }
    }

    public void displayBooks() {

        if (count == 0) {
            System.out.println("No Books Available.");
            return;
        }

        for (int i = 0; i < count; i++) {
            books[i].displayBookInfo();
            books[i].displayBookType();
            System.out.println("----------------------");
        }
    }

    public void displayAvailableBooks() {

        boolean found = false;

        for (int i = 0; i < count; i++) {

            if (!books[i].getIsIssue()) {

                books[i].displayBookInfo();
                books[i].displayBookType();

                System.out.println("----------------------");

                found = true;
            }
        }

        if (!found) {
            System.out.println("No Available Books.");
        }
    }
    public void issue(int id) {
        for (int i = 0; i < count; i++) {
            if (books[i].getId() == id) {
                if (!books[i].getIsIssue()) {
                    books[i].setIsIssue(true);
                    System.out.println("Book issued successfully.");
                } else {
                    System.out.println("Book is already issued.");
                }
                return;
            }
        }
        System.out.println("Book not found.");
    }
    public void returnBook(int id) {
        for (int i = 0; i < count; i++) {
            if (books[i].getId() == id) {
                if (books[i].getIsIssue()) {
                    books[i].setIsIssue(false);
                    System.out.println("Book returned successfully.");
                } else {
                    System.out.println("Book was not issued.");
                }
                return;
            }
        }
        System.out.println("Book not found.");
    }
}