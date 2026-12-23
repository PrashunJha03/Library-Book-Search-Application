package com.cdac;

import java.io.*;
import java.sql.*;
import java.util.*;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.annotation.WebServlet;

@WebServlet("/BookSearchServlet")
public class BookSearchServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if (session == null ||
            session.getAttribute("username") == null) {

            response.sendRedirect("index.html");
            return;
        }

        String searchType = request.getParameter("searchType");
        String searchValue = request.getParameter("searchValue");

        String sql = "";

        if ("id".equals(searchType)) {

            sql = "SELECT * FROM book WHERE book_id = ?";

        } else if ("title".equals(searchType)) {

            sql = "SELECT * FROM book WHERE book_title LIKE ?";

        } else if ("author".equals(searchType)) {

            sql = "SELECT * FROM book WHERE author_name LIKE ?";

        } else {

            response.sendError(400, "Invalid search type");
            return;
        }

        ArrayList<String[]> books = new ArrayList<>();

        try (
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql)
        ) {

            if ("id".equals(searchType)) {

                ps.setInt(1, Integer.parseInt(searchValue));

            } else {

                ps.setString(1, "%" + searchValue + "%");
            }

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                String[] book = new String[7];

                book[0] = rs.getString("book_id");
                book[1] = rs.getString("book_title");
                book[2] = rs.getString("author_name");
                book[3] = rs.getString("publisher");
                book[4] = rs.getString("category");
                book[5] = rs.getString("price");
                book[6] = rs.getString("available_copies");

                books.add(book);
            }

            request.setAttribute("books", books);

            RequestDispatcher rd =
                request.getRequestDispatcher("bookDetails.jsp");

            rd.forward(request, response);

        } catch (NumberFormatException e) {

            response.sendError(400, "Book ID must be a valid number");

        } catch (Exception e) {

            e.printStackTrace();
            response.sendError(500, "Book search failed");
        }
    }
}