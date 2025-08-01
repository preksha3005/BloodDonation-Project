<%@ page import="java.util.*" %>
<%@ page import="com.model.BloodUsers" %>
<%@ page import="com.model.BloodRequests" %>
<%@ page import="com.model.BloodDonorDetails" %>
<%@ page import="com.dao.BloodRequestsDaoImpl" %>
<%@ page import="com.dao.BloodRequestsDao" %>
<%@ page import="com.dto.RequestsOfRecipient" %>

<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8">
  <title>Requests Sent</title>
  <style>
    body {
      background-color: #121212;
      color: #f0f0f0;
      font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
      display: flex;
      flex-direction: column;
      align-items: center;
      min-height: 100vh;
      margin: 0;
      padding: 40px 20px;
    }

    h2 {
      color: #ff6b6b;
      margin-bottom: 30px;
      font-size: 28px;
      border-bottom: 2px solid #ff6b6b;
      padding-bottom: 10px;
    }

    table {
      width: 100%;
      max-width: 800px;
      border-collapse: collapse;
      background-color: #1e1e1e;
      box-shadow: 0 0 12px rgba(255, 107, 107, 0.1);
      border-radius: 8px;
      overflow: hidden;
    }

    th, td {
      padding: 12px 16px;
      text-align: left;
      border-bottom: 1px solid #333;
    }

    th {
      background-color: #2d2d2d;
      color: #ffaaaa;
      font-weight: 600;
    }

    td {
      color: #dddddd;
    }

    tr:hover {
      background-color: #2a2a2a;
    }

    p {
      color: #bbbbbb;
      font-size: 16px;
      margin-top: 20px;
    }

    a {
      margin-top: 30px;
      display: inline-block;
      padding: 10px 24px;
      background-color: #ff4c4c;
      color: white;
      text-decoration: none;
      border-radius: 6px;
      font-weight: bold;
      transition: background-color 0.3s ease;
    }

    a:hover {
      background-color: #ff6b6b;
    }
  </style>
</head>
<body>
<%
  int recipientId = Integer.parseInt(request.getParameter("recipientId"));
  List<RequestsOfRecipient> reqRecipientList = new ArrayList<>();
  BloodRequestsDao bloodRequestsDao = new BloodRequestsDaoImpl();
  reqRecipientList = bloodRequestsDao.getRequestByRecipientId(recipientId);
%>

<h2>Requests Sent</h2>

<% if (reqRecipientList != null && !reqRecipientList.isEmpty()) { %>
  <table>
    <tr>
      <th>Donor ID</th>
      <th>Donor Name</th>
      <th>Blood Group</th>
      <th>Location</th>
      <th>Date of Request</th>
      <th>Status</th>
      <th>Contact</th>
    </tr>
    <% for(RequestsOfRecipient req : reqRecipientList) { %>
    <tr>
      <td><%= req.getDonorId() %></td>
      <td><%= req.getDonorName() %></td>
      <td><%= req.getBloodGroup() %></td>
      <td><%= req.getLocation() %></td>
      <td><%= req.getRequestDate() %></td>
      <td><%= req.getStatus() %></td>
      <td>
      <% if("Accepted".equalsIgnoreCase(req.getStatus())) { %>
      <%= req.getDonorEmail() %>
      <% } else { %>
      Not Available
      <% } %>
      </td>
    </tr>
    <% } %>
  </table>
<% } else { %>
  <p>No requests sent.</p>
<% } %>

<a href="recipientHome.jsp">Go Back</a>
</body>
</html>
