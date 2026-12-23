<%@ page session="false" %>
<%
    HttpSession userSession = request.getSession(false);

    if (userSession == null ||
        userSession.getAttribute("username") == null) {

        response.sendRedirect("index.html");
        return;
    }

    response.setHeader("Cache-Control", "no-store");
%>

<!DOCTYPE html>
<html>
<head>
    <title>Book Search</title>
    <link rel="stylesheet" href="css/style.css">
</head>

<body>

    <div class="container">

        <h2>Library Book Search</h2>

        <p>Welcome, <%= userSession.getAttribute("username") %></p>

        <form action="BookSearchServlet" method="get">

            <label>Search By:</label>

            <select name="searchType">

                <option value="id">Book ID</option>

                <option value="title">Book Title</option>

                <option value="author">Author Name</option>

            </select>

            <label>Enter Search Value:</label>

            <input type="text" name="searchValue" required>

            <button type="submit">Search Book</button>

        </form>

        <br>

        <a href="LogoutServlet">Logout</a>

    </div>

</body>
</html>