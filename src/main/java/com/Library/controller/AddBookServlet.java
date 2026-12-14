
package com.Library.controller;

import java.io.IOException;

import com.Library.dao.BookDAO;
import com.Library.model.Book;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/add-book")
public class AddBookServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        String title = request.getParameter("title");
        String author = request.getParameter("author");
        String category = request.getParameter("category");

        try {
            int quantity = Integer.parseInt(
                    request.getParameter("quantity"));

            if (quantity <= 0 || title == null ||
                title.trim().isEmpty() || author == null ||
                author.trim().isEmpty()) {

                response.sendError(
                    HttpServletResponse.SC_BAD_REQUEST,
                    "Please enter valid book details.");
                return;
            }

            Book book = new Book(
                    title.trim(),
                    author.trim(),
                    category,
                    quantity,
                    quantity
            );

            BookDAO dao = new BookDAO();

            if (dao.addBook(book)) {

                response.setContentType("text/html");
                response.getWriter().println(
                    "<h2>Book Added Successfully!</h2>");
                response.getWriter().println(
                    "<a href='add-book.html'>Add Another Book</a>");
                response.getWriter().println(
                    "<br><a href='index.html'>Home</a>");

            } else {
                response.sendError(500,
                        "Unable to add book.");
            }

        } catch (NumberFormatException e) {
            response.sendError(400,
                    "Quantity must be a valid number.");
        }
    }
}
