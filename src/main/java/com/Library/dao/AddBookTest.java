
package com.Library.dao;

import com.Library.model.Book;

public class AddBookTest {

    public static void main(String[] args) {

        Book book = new Book(
            "Java Programming",
            "James Gosling",
            "Programming",
            10,
            10
        );

        BookDAO dao = new BookDAO();

        boolean result = dao.addBook(book);

        if (result) {
            System.out.println("Book Added Successfully!");
        } else {
            System.out.println("Book Insertion Failed!");
        }
    }
}
