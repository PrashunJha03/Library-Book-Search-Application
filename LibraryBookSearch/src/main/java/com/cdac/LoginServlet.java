package com.cdac;

import java.io.*;
import java.sql.*;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.annotation.WebServlet;

@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        String username = request.getParameter("username");
        String password = request.getParameter("password");

        String sql = "SELECT * FROM users "
                   + "WHERE username = ? AND password = ?";

        try (
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql)
        ) {

            ps.setString(1, username);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                HttpSession session = request.getSession();

                session.setAttribute("username", username);

                response.sendRedirect("search.jsp");

            } else {

                response.setContentType("text/html");

                PrintWriter out = response.getWriter();

                out.println("<h2>Invalid Username or Password</h2>");
                out.println("<a href='index.html'>Try Again</a>");
            }

        } catch (Exception e) {

            e.printStackTrace();
            response.sendError(500, "Login failed");
        }
    }
}