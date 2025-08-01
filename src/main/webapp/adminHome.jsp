<%@ page import="com.model.BloodUsers" %>
<%@ page import="com.model.BloodDonorDetails" %>
<%@ page import="com.model.BloodRequests" %>
<%@ page import="com.dao.BloodDonorDao" %>
<%@ page import="com.dao.BloodDonorDaoImpl" %>
<%@ page import="com.dao.BloodRequestsDao" %>
<%@ page import="com.dao.BloodRequestsDaoImpl" %>
<%@ page import="com.dao.BloodUsersDao" %>
<%@ page import="com.dao.BloodUsersDaoImpl" %>

<%
    BloodUsers user = (BloodUsers) session.getAttribute("loggedInUser");
    if (user == null || !"admin".equalsIgnoreCase(user.getRole())) {
        response.sendRedirect("index.html");
        return;
    }

    BloodDonorDao bloodDonorDao = new BloodDonorDaoImpl();
    int donorCount = bloodDonorDao.getDonorCount();

    BloodUsersDao bloodUsersDao = new BloodUsersDaoImpl();
    int recipientCount = bloodUsersDao.getRecipientCount();

    BloodRequestsDao bloodRequestsDao = new BloodRequestsDaoImpl();
    int requestCount = bloodRequestsDao.getRequestCount();
%>

<html>
<head>
    <title>Admin Dashboard</title>
    <style>
        body {
            font-family: 'Segoe UI', Tahoma, sans-serif;
            background-color: #121212;
            color: #f8f8f8;
            margin: 0;
            padding: 0;
            display: flex;
            justify-content: center;
            align-items: center;
            min-height: 100vh;
        }

        .dashboard-container {
            background-color: #1e1e1e;
            padding: 40px 50px;
            border-radius: 16px;
            box-shadow: 0 8px 24px rgba(0, 0, 0, 0.4);
            text-align: center;
            width: 90%;
            max-width: 480px;
        }

        h2 {
            color: #ff4c4c;
            margin-bottom: 30px;
        }

        .stats p {
            font-size: 16px;
            margin: 12px 0;
            color: #e0e0e0;
        }

        .actions {
            margin-top: 30px;
        }

        .actions a {
            text-decoration: none;
            background-color: #ff4c4c;
            color: white;
            padding: 10px 20px;
            margin: 8px;
            border-radius: 8px;
            display: inline-block;
            transition: background-color 0.3s ease;
            font-size: 14px;
        }

        .actions a:hover {
            background-color: #cc3b3b;
        }

        .logout-btn {
            background-color: #b22222;
            color: white;
            padding: 10px 22px;
            border: none;
            border-radius: 8px;
            font-size: 14px;
            cursor: pointer;
            margin-top: 25px;
            transition: background-color 0.3s ease;
        }

        .logout-btn:hover {
            background-color: #8b1a1a;
        }
    </style>
</head>
<body>
    <div class="dashboard-container">
        <h2>Welcome Admin </h2>

        <div class="stats">
            <p><strong>Total Donors:</strong> <%= donorCount %></p>
            <p><strong>Total Recipients:</strong> <%= recipientCount %></p>
            <p><strong>Total Requests:</strong> <%= requestCount %></p>
        </div>

        <div class="actions">
            <a href="allDonorList.jsp">All Donors</a>
            <a href="allRecipientList.jsp">All Recipients</a>
            <a href="allRequestList.jsp">All Requests</a>
        </div>

        <form action="LogoutServlet">
            <button type="submit" class="logout-btn">Logout</button>
        </form>
    </div>
</body>
</html>
