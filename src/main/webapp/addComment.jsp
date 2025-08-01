<%--

<%@ page import="java.util.*" %>
<%@ page import="com.model.SocialUsers" %>

<html>
 <body>
 <%
   SocialUsers user = (SocialUsers) session.getAttribute("loggedInUser");
   int userId = user.getUserId();
    int postId = Integer.parseInt(request.getParameter("postId"));
 %>
    <h1> Add a comment </h1>
    <form action="AddCommentServlet">
      <input type="hidden" name="postId" value="<%= postId %>">
      <input type="hidden" name="userId" value="<%= userId %>">
      <input type="text" placeholder="Add a comment" name="comment" required>
      <button type="submit"> Add comment </button>
    </form>

 </body>
</html>

--%>

<%@ page import="java.util.*" %>
<%@ page import="com.model.SocialUsers" %>

<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Add Comment</title>
    <style>
        body {
            background-color: #f9f9f9;
            font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
            display: flex;
            justify-content: center;
            align-items: center;
            height: 100vh;
            margin: 0;
        }

        form {
            background: #fff;
            padding: 40px;
            border-radius: 10px;
            box-shadow: 0 4px 10px rgba(0,0,0,0.1);
            width: 300px;
            text-align: center;
        }

        h1 {
            margin-bottom: 20px;
            font-weight: 500;
            color: #333;
        }

        input[type="text"] {
            width: 100%;
            padding: 10px;
            margin-bottom: 20px;
            border: 1px solid #ddd;
            border-radius: 6px;
            font-size: 14px;
        }

        button {
            width: 100%;
            background-color: #4CAF50;
            color: white;
            padding: 10px;
            border: none;
            border-radius: 6px;
            cursor: pointer;
            font-size: 16px;
            transition: background-color 0.3s ease;
        }

        button:hover {
            background-color: #45a049;
        }
    </style>
</head>
<body>
<%
    SocialUsers user = (SocialUsers) session.getAttribute("loggedInUser");
    int userId = user.getUserId();
    int postId = Integer.parseInt(request.getParameter("postId"));
%>
    <form action="AddCommentServlet">
        <h1>Add a Comment</h1>
        <input type="hidden" name="postId" value="<%= postId %>">
        <input type="hidden" name="userId" value="<%= userId %>">
        <input type="text" placeholder="Add a comment" name="comment" required>
        <button type="submit">Add Comment</button>
    </form>
</body>
</html>
