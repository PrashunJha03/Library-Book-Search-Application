<%@ page import="java.util.ArrayList" %>
<%@ page session="false" %>

<%
    HttpSession userSession = request.getSession(false);

    if (userSession == null ||
        userSession.getAttribute("username") == null) {

        response.sendRedirect("index.html");
        return;
    }

    response.setHeader("Cache-Control", "no-store");

    ArrayList<String[]> books =
        (ArrayList<String[]>) request.getAttribute("books");

    if (books == null) {
        response.sendRedirect("search.jsp");
        return;
    }
%>

<!DOCTYPE html>
<html>
<head>
    <title>Book Details</title>
    <link rel="stylesheet" href="css/style.css">
</head>

<body>

    <div class="container">

        <h2>Book Search Results</h2>

        <% if (books.isEmpty()) { %>

            <p>No matching books found.</p>

        <% } else { %>

            <table>

                <tr>
                    <th>ID</th>
                    <th>Title</th>
                    <th>Author</th>
                    <th>Publisher</th>
                    <th>Category</th>
                    <th>Price</th>
                    <th>Copies</th>
                </tr>

                <% for (String[] book : books) { %>

                    <tr>
                        <% for (String value : book) { %>
                            <td><%= value %></td>
                        <% } %>
                    </tr>

                <% } %>

            </table>

        <% } %>

        <br>

        <a href="search.jsp">Search Again</a>

        <br><br>

        <a href="LogoutServlet">Logout</a>

    </div>

</body>
</html>