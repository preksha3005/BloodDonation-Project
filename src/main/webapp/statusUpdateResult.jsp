<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
  <head>
    <title>Status Update</title>
    <style>
      body {
        background-color: #121212;
        color: #e0e0e0;
        font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
        display: flex;
        flex-direction: column;
        align-items: center;
        justify-content: center;
        height: 100vh;
        margin: 0;
      }

      h2 {
        background-color: #1f1f1f;
        padding: 20px 30px;
        border-radius: 10px;
        box-shadow: 0 4px 12px rgba(0, 0, 0, 0.4);
        text-align: center;
        max-width: 600px;
      }

      a {
        margin-top: 30px;
        padding: 12px 24px;
        background-color: #c62828;
        color: #fff;
        text-decoration: none;
        border-radius: 6px;
        font-weight: 500;
        transition: background-color 0.3s ease;
      }

      a:hover {
        background-color: #b71c1c;
      }
    </style>
  </head>
  <body>
    <h2><%= request.getAttribute("msg") %></h2>
    <a href="donorHome.jsp">Go back</a>
  </body>
</html>
