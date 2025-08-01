<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
  <head>
    <style>
      body {
        background-color: #121212;
        color: #f0f0f0;
        font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
        display: flex;
        flex-direction: column;
        align-items: center;
        justify-content: center;
        height: 100vh;
        margin: 0;
      }

      h2 {
        background-color: #1e1e1e;
        padding: 20px 30px;
        border-radius: 12px;
        box-shadow: 0 4px 15px rgba(0, 0, 0, 0.4);
        text-align: center;
        max-width: 600px;
      }

      a {
        margin-top: 30px;
        padding: 12px 25px;
        background-color: #c62828;
        color: white;
        text-decoration: none;
        border-radius: 8px;
        font-size: 16px;
        transition: background-color 0.3s ease;
      }

      a:hover {
        background-color: #b71c1c;
      }
    </style>
    <title>Status Update</title>
  </head>
  <body>
    <h2><%= request.getAttribute("msg") %></h2>
    <a href="recipientHome.jsp">Go back</a>
  </body>
</html>
