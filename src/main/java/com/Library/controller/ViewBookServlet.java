
package com.Library.controller;

import java.io.IOException;

import java.io.PrintWriter;
import java.util.List;

import com.Library.dao.BookDAO;
import com.Library.model.Book;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/view-books")
public class ViewBookServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html;charset=UTF-8");

        BookDAO dao = new BookDAO();
        List<Book> books = dao.getAllBooks();

        PrintWriter out = response.getWriter();

        out.println("<html><head><title>All Books</title></head><body>");

        out.println("<h1>Library Management System</h1>");
        out.println("<h2>All Books</h2>");

        out.println("<table border='1' cellpadding='10'>");

        out.println("<tr>");
        out.println("<th>ID</th>");
        out.println("<th>Title</th>");
        out.println("<th>Author</th>");
        out.println("<th>Category</th>");
        out.println("<th>Quantity</th>");
        out.println("<th>Available</th>");
        out.println("</tr>");

        for (Book book : books) {

            out.println("<tr>");

            out.println("<td>" + book.getBookId() + "</td>");
            out.println("<td>" + book.getTitle() + "</td>");
            out.println("<td>" + book.getAuthor() + "</td>");
            out.println("<td>" + book.getCategory() + "</td>");
            out.println("<td>" + book.getQuantity() + "</td>");
            out.println("<td>" + book.getAvailable() + "</td>");

            out.println("</tr>");
        }

        out.println("</table>");

        out.println("<br><a href='index.html'>Back to Home</a>");

        out.println("</body></html>");
    }
}
