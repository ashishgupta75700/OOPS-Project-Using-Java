package org.example;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Library library = new Library();

        int choice;

        do {
            System.out.println("\n=== Library Management System ===");
            System.out.println("1. Add Book");
            System.out.println("2. Display Books");
            System.out.println("3. Display Available Books");
            System.out.println("4. Search Book By ID");
            System.out.println("5. Issue Book");
            System.out.println("6. Return Book");
            System.out.println("7. Remove Book From Library");
            System.out.println("8. Exit");
            System.out.print("Enter Choice: ");

            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter Book ID: ");
                    int id = sc.nextInt();
                    sc.nextLine(); // consume newline

                    System.out.print("Enter Book Name: ");
                    String title = sc.nextLine();

                    System.out.print("Enter Book Author: ");
                    String author = sc.nextLine();

                    System.out.println("Select Book Type:");
                    System.out.println("1. Printed Book");
                    System.out.println("2. E-Book");

                    int type = sc.nextInt();

                    Book book;

                    if (type == 1) {
                        book = new PrintedBook(id, title, author);
                    } else {
                        book = new EBook(id, title, author);
                    }

                    library.addBook(book);
                    break;

                case 2:
                    library.displayBooks();
                    break;

                case 3:
                    library.displayAvailableBooks();
                    break;

                case 4:
                    System.out.println("Exiting...");
                    break;
                case 5:
                    System.out.println("Enter issue id: ");
                    int selectedId=sc.nextInt();

                    library.issue(selectedId);
                    break;
                case 6:
                    System.out.print("Enter return id: ");
                    int returnId = sc.nextInt();
                    library.returnBook(returnId);
                    break;

                default:
                    System.out.println("Invalid Choice!");
                    break;
            }

        } while (choice != 8);

        sc.close();
    }
}