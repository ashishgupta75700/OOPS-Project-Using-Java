package org.example;

public class PrintedBook extends Book {

        public PrintedBook(int id, String title, String Author){
            super(id,title,Author);

        }
        @Override
        public void displayBookType(){
            System.out.println("Type: Printed Book");
        }
    }

