<%@ page import="com.model.BloodUsers" %>
<%
    BloodUsers user = (BloodUsers) session.getAttribute("loggedInUser");
    if (user == null || !"recipient".equalsIgnoreCase(user.getRole())) {
        response.sendRedirect("index.html");
        return;
    }
%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Recipient Dashboard</title>
    <style>
        body {
            background-color: #121212;
            color: #fff;
            font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
            display: flex;
            flex-direction: column;
            align-items: center;
            padding-top: 50px;
        }

        h2 {
            font-size: 28px;
            color: #ffffff;
            margin-bottom: 30px;
        }

        .info, .actions {
            background-color: #1e1e1e;
            border-radius: 12px;
            padding: 25px 30px;
            margin-bottom: 20px;
            box-shadow: 0 4px 12px rgba(0, 0, 0, 0.5);
            width: 300px;
            text-align: center;
        }

        .info p {
            margin: 10px 0;
            font-size: 16px;
        }

        .info strong {
            color: #ff6b6b; /* Coral red tone */
        }

        form {
            margin-top: 15px;
        }

        button {
            background-color: #ff6b6b;
            color: white;
            border: none;
            padding: 12px 18px;
            font-size: 15px;
            border-radius: 8px;
            cursor: pointer;
            width: 100%;
            transition: background-color 0.3s ease;
        }

        button:hover {
            background-color: #ff4d4d;
        }
    </style>
</head>
<body>

    <h2>Welcome, <%= user.getName() %></h2>

    <div class="info">
        <p><strong>User ID:</strong> <%= user.getUserId() %></p>
        <p><strong>Role:</strong> Recipient</p>
    </div>

    <div class="actions">
        <form action="viewRecipientRequests.jsp">
            <input type="hidden" name="recipientId" value="<%= user.getUserId() %>">
            <button type="submit">View My Requests</button>
        </form>

        <form action="findDonor.jsp">
            <button type="submit">Find Donor</button>
        </form>

        <form action="LogoutServlet">
            <button type="submit">Logout</button>
        </form>
    </div>

</body>
</html>
