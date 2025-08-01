<%--

<%@ page import="java.util.*" %>
<%@ page import="com.dto.PostUserJoin" %>

<html>
 <body>
<h1>All Posts</h1>
   <%
      List<PostUserJoin> posts = (List<PostUserJoin>) request.getAttribute("posts");
      int lastId=-1;
      for(PostUserJoin post:posts){
      if (lastId != -1 && lastId != post.getPostId()) {
      %>
      </ul>
      <hr>
      <%
      }
      if (lastId != post.getPostId()) {
      %>

    <span><strong>Post author:</strong> <%= post.getPostAuthor() %></span>
    <p><%= post.getPostTime() %></p>
    <p><strong>Post title:</strong> <%= post.getTitle() %></p>
    <p><strong>Post Content:</strong> <%= post.getContent() %></p>

    <br/>

<form action="addComment.jsp">
      <input type="hidden" name="postId" value="<%= post.getPostId() %>">
      <button type="submit">Add comment</button>

    </form>

    <br/>

 <p><strong>Comments:</strong></p>
     <ul>
    <%
    }
    if(post.getComment()!=null){
    %>
    <li>
    <span><%= post.getComment() %> </span> (
    <span><%= post.getCommentAuthor() %> </span> ) |
    <span><%= post.getCommentTime() %> </span>
</li>
<%
    }

    lastId = post.getPostId();
  }


 if (lastId != -1) {
%>
</ul>
<hr>
<%
  }
%>
<a href="home.jsp">Go back </a>
    </body>
    </html>

--%>


<%@ page import="java.util.*" %>
<%@ page import="com.dto.PostUserJoin" %>

<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>All Posts</title>
    <style>
        body {
            background-color: #f9f9f9;
            font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
            padding: 40px;
            margin: 0;
        }

        h1 {
            text-align: center;
            color: #333;
            font-weight: 500;
            margin-bottom: 40px;
        }

        .post {
            background: #fff;
            border-radius: 10px;
            box-shadow: 0 4px 10px rgba(0,0,0,0.1);
            padding: 20px 30px;
            margin-bottom: 40px;
        }

        .post span,
        .post p {
            color: #333;
            font-size: 14px;
            margin: 5px 0;
        }

        .comments {
            margin-top: 20px;
            padding-left: 20px;
        }

        .comments p {
            font-weight: bold;
            margin-bottom: 10px;
        }

        ul {
            list-style-type: disc;
            margin: 0;
            padding-left: 20px;
        }

        li {
            margin-bottom: 5px;
            color: #555;
        }

        form {
            margin-top: 15px;
        }

        button {
            background-color: #4CAF50;
            border: none;
            color: white;
            padding: 8px 16px;
            border-radius: 6px;
            cursor: pointer;
            font-size: 14px;
            transition: background-color 0.3s ease;
        }

        button:hover {
            background-color: #45a049;
        }

        a {
            display: inline-block;
            margin-top: 20px;
            padding: 10px 20px;
            background-color: #4CAF50;
            color: white;
            text-decoration: none;
            border-radius: 6px;
            transition: background-color 0.3s ease;
        }

        a:hover {
            background-color: #45a049;
        }

        hr {
            border: 0;
            border-top: 1px solid #ddd;
            margin: 20px 0;
        }
    </style>
</head>
<body>
<h1>All Posts</h1>
<%
    List<PostUserJoin> posts = (List<PostUserJoin>) request.getAttribute("posts");
    int lastId = -1;
    for (PostUserJoin post : posts) {
        if (lastId != -1 && lastId != post.getPostId()) {
%>
</ul>
</div>
<%
        }
        if (lastId != post.getPostId()) {
%>
<div class="post">
    <span><strong>Post author:</strong> <%= post.getPostAuthor() %></span><br/>
    <span><%= post.getPostTime() %></span>
    <p><strong>Post title:</strong> <%= post.getTitle() %></p>
    <p><strong>Post content:</strong> <%= post.getContent() %></p>

    <form action="addComment.jsp">
        <input type="hidden" name="postId" value="<%= post.getPostId() %>">
        <button type="submit">Add comment</button>
    </form>

    <div class="comments">
        <p>Comments:</p>
        <ul>
<%
        }
        if (post.getComment() != null) {
%>
    <li>
        <span><%= post.getComment() %></span> (
        <span><%= post.getCommentAuthor() %></span> |
        <span><%= post.getCommentTime() %></span>)
    </li>
<%
        }
        lastId = post.getPostId();
    }
    if (lastId != -1) {
%>
        </ul>
    </div>
</div>
<%
    }
%>
<a href="home.jsp">Go back</a>
</body>
</html>
