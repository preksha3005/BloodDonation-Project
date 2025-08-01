<%@ page import="java.util.*" %>
<%@ page import="com.dao.BloodDonorDao" %>
<%@ page import="com.dto.SearchDonorDTO" %>
<%@ page import="com.dao.BloodDonorDaoImpl" %>
<%@ page import="com.model.BloodDonorDetails" %>
<%@ page import="com.model.BloodUsers" %>
<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8">
  <title>Find Blood Donors</title>
  <style>
    body {
      font-family: 'Segoe UI', sans-serif;
      background-color: #121212;
      color: #f0f0f0;
      padding: 40px;
      margin: 0;
    }

    h2 {
      color: #ff6b6b;
      font-size: 28px;
      border-bottom: 2px solid #ff6b6b;
      padding-bottom: 10px;
      margin-bottom: 30px;
      text-align: center;
    }

    .form-wrapper {
      display: flex;
      justify-content: center;
      margin-bottom: 40px;
    }

    form.search-form {
      background-color: #1e1e1e;
      padding: 25px;
      border-radius: 10px;
      box-shadow: 0 0 12px rgba(255, 107, 107, 0.1);
      max-width: 500px;
      width: 100%;
    }

    form.search-form label {
      display: block;
      margin-bottom: 8px;
      font-weight: 500;
      color: #ddd;
    }

    form.search-form input[type="text"] {
      width: 100%;
      padding: 10px;
      margin-bottom: 20px;
      border: none;
      border-radius: 6px;
      background-color: #2b2b2b;
      color: #f0f0f0;
    }

    form.search-form button {
      background-color: #ff4c4c;
      color: white;
      padding: 10px 20px;
      border: none;
      border-radius: 6px;
      font-weight: bold;
      cursor: pointer;
      transition: background 0.3s;
      width: 100%;
    }

    form.search-form button:hover {
      background-color: #ff6b6b;
    }

    table {
      width: 100%;
      background-color: #1e1e1e;
      border-collapse: collapse;
      border-radius: 8px;
      overflow: hidden;
      box-shadow: 0 0 12px rgba(255, 107, 107, 0.1);
    }

    th, td {
      padding: 14px;
      text-align: center;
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

    td form button {
      background-color: #ff4c4c;
      border: none;
      color: white;
      border-radius: 6px;
      padding: 8px 14px;
      font-weight: bold;
      cursor: pointer;
    }

    td form button:hover {
      background-color: #ff6b6b;
    }

    .back-link {
      display: inline-block;
      margin-top: 30px;
      color: #ff6b6b;
      font-weight: bold;
      text-decoration: none;
    }

    .back-link:hover {
      text-decoration: underline;
    }

    .no-results {
      background-color: #1e1e1e;
      color: #ccc;
      padding: 20px;
      border-radius: 8px;
      box-shadow: 0 0 10px rgba(255, 107, 107, 0.05);
      text-align: center;
      margin-top: 30px;
    }
  </style>
</head>
<body>

<%
  BloodUsers user = (BloodUsers)session.getAttribute("loggedInUser");
  if(user == null || !"recipient".equalsIgnoreCase(user.getRole())){
    response.sendRedirect("index.html");
    return;
  }

  String selectedGroup = request.getParameter("bloodGroup");
  String selectedLocation = request.getParameter("location");
  List<SearchDonorDTO> matchingDonors = new ArrayList<>();

  if(selectedGroup != null && selectedLocation != null){
     BloodDonorDao dao = new BloodDonorDaoImpl();
     matchingDonors = dao.searchDonor(selectedGroup, selectedLocation);
  }
%>

<h2>Find Blood Donors</h2>

<!-- 🔍 Search Form -->
<div class="form-wrapper">
  <form class="search-form" action="findDonor.jsp">
    <label for="bloodGroup">Blood Group:</label>
    <input type="text" name="bloodGroup" id="bloodGroup" required>

    <label for="location">Location:</label>
    <input type="text" name="location" id="location" required>

    <button type="submit">Search</button>
  </form>
</div>

<!-- Donor Results Table -->
<% if (!matchingDonors.isEmpty()) { %>
  <table>
    <tr>
      <th>Donor Name</th>
      <th>Blood Group</th>
      <th>Location</th>
      <th>Availability</th>
      <th>Action</th>
    </tr>
    <% for (SearchDonorDTO donor : matchingDonors) { %>
    <tr>
      <td><%= donor.getDonorName() %></td>
      <td><%= donor.getBloodGroup() %></td>
      <td><%= donor.getLocation() %></td>
      <td><%= donor.getAvailability() %></td>
      <td>
        <form action="SendRequestServlet">
          <input type="hidden" name="donorId" value="<%= donor.getDonorId() %>">
          <input type="hidden" name="recipientId" value="<%= user.getUserId() %>">
          <button type="submit">Send Request</button>
        </form>
      </td>
    </tr>
    <% } %>
  </table>
<% } else if (selectedGroup != null && selectedLocation != null) { %>
  <div class="no-results">
    <h3>No Matching Donors Found</h3>
  </div>
<% } %>

<a href="recipientHome.jsp" class="back-link">&larr; Go Back</a>

</body>
</html>
