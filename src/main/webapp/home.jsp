<%-- <%@ page import="java.util.*" %>
<%@ page import="com.model.SocialUsers" %>
<%@ page import="com.dao.SocialPostDao" %>
<%@ page import="com.dao.SocialCommentsDao" %>
<%@ page import="com.dao.SocialPostDaoImpl" %>
<%@ page import="com.dao.SocialCommentsDaoImpl" %>

<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Home Page</title>
</head>
<body>
<button><a href="createPost.html">Create Post</a></button>
<button><a href="ViewAllServlet">View All Posts</a></button>
<br/><br/>
<button><a href="LogoutServlet">Logout</a></button>

<%
SocialUsers user = (SocialUsers) session.getAttribute("loggedInUser");
int userId = user.getUserId();
SocialPostDao socialPostDao = new SocialPostDaoImpl();
int postCount = socialPostDao.getPostCount(userId);

SocialCommentsDao socialCommentsDao = new SocialCommentsDaoImpl();
int commentCount = socialCommentsDao.getCommentCount(userId);
%>

<div>
 <p><strong>Post Count: </strong> <%= postCount %> </p>
 <p><strong>Comment Count: </strong> <%= commentCount %> </p>
</div>
</body>
</html>

--%>

<%@ page import="java.util.*" %>
<%@ page import="com.model.SocialUsers" %>
<%@ page import="com.dao.SocialPostDao" %>
<%@ page import="com.dao.SocialCommentsDao" %>
<%@ page import="com.dao.SocialPostDaoImpl" %>
<%@ page import="com.dao.SocialCommentsDaoImpl" %>

<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Home Page</title>
    <style>
        body {
            background-color: #f9f9f9;
            font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
            display: flex;
            flex-direction: column;
            align-items: center;
            justify-content: center;
            min-height: 100vh;
            margin: 0;
        }

        .button-container {
            display: flex;
            flex-direction: column;
            align-items: center;
            gap: 15px;
            margin-bottom: 40px;
        }

        button {
            background-color: #4CAF50;
            border: none;
            color: white;
            padding: 12px 25px;
            text-align: center;
            text-decoration: none;
            display: inline-block;
            font-size: 16px;
            border-radius: 8px;
            cursor: pointer;
            transition: background-color 0.3s ease;
            width: 200px;
        }

        button:hover {
            background-color: #45a049;
        }

        button a {
            color: white;
            text-decoration: none;
            display: block;
            width: 100%;
            height: 100%;
        }

        .stats {
            background: #fff;
            padding: 20px 30px;
            border-radius: 10px;
            box-shadow: 0 4px 10px rgba(0,0,0,0.1);
            text-align: center;
        }

        .stats p {
            margin: 10px 0;
            font-size: 16px;
            color: #333;
        }
    </style>
</head>
<body>

<div class="button-container">
    <button><a href="createPost.html">Create Post</a></button>
    <button><a href="ViewAllServlet">View All Posts</a></button>
    <button><a href="LogoutServlet">Logout</a></button>
</div>

<%
    SocialUsers user = (SocialUsers) session.getAttribute("loggedInUser");
    int userId = user.getUserId();
    SocialPostDao socialPostDao = new SocialPostDaoImpl();
    int postCount = socialPostDao.getPostCount(userId);

    SocialCommentsDao socialCommentsDao = new SocialCommentsDaoImpl();
    int commentCount = socialCommentsDao.getCommentCount(userId);
%>

<div class="stats">
    <p><strong>Post Count:</strong> <%= postCount %></p>
    <p><strong>Comment Count:</strong> <%= commentCount %></p>
</div>

</body>
</html>
