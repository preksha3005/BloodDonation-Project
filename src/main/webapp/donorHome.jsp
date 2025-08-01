<%@ page import="com.model.BloodUsers" %>
<%@ page import="com.model.BloodDonorDetails" %>

<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Donor Dashboard</title>
    <style>
        body {
            background-color: #121212;
            color: #f0f0f0;
            font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
            display: flex;
            justify-content: center;
            align-items: center;
            flex-direction: column;
            min-height: 100vh;
            margin: 0;
            padding: 20px;
        }

        h2 {
            color: #ffffff;
            margin-bottom: 30px;
            font-size: 26px;
        }

        form {
            background-color: #1f1f1f;
            padding: 30px;
            border-radius: 10px;
            box-shadow: 0 0 10px rgba(200, 200, 200, 0.05);
            width: 100%;
            max-width: 400px;
            margin-bottom: 30px;
        }

        label {
            display: block;
            margin-bottom: 6px;
            font-weight: 600;
            color: #cccccc;
        }

        input[type="text"],
        select {
            width: 100%;
            padding: 10px;
            margin-bottom: 15px;
            border: 1px solid #333;
            border-radius: 6px;
            background-color: #2c2c2c;
            color: #ffffff;
        }

        input[type="submit"],
        button {
            width: 100%;
            background-color: #ff6b6b;
            color: white;
            padding: 12px;
            border: none;
            border-radius: 6px;
            cursor: pointer;
            font-size: 16px;
            margin-top: 10px;
            transition: background-color 0.3s ease;
        }

        input[type="submit"]:hover,
        button:hover {
            background-color: #ffaaaa;
        }

        .summary-box {
            background-color: #1f1f1f;
            padding: 30px;
            border-radius: 10px;
            box-shadow: 0 0 12px rgba(255, 255, 255, 0.05);
            width: 100%;
            max-width: 400px;
            margin-bottom: 30px;
            text-align: center;
        }

        .summary-box strong {
            font-size: 18px;
            color: #ffffff;
        }

        .summary-box b {
            color: #ff6b6b;
        }
    </style>

</head>
<body>
<%
    HttpSession session1 = request.getSession(false);
    BloodUsers user = (BloodUsers) session1.getAttribute("loggedInUser");
    BloodDonorDetails donorDetails = (BloodDonorDetails) session1.getAttribute("donorDetails");

    boolean isProfileComplete = (donorDetails != null);
%>

<h2>Welcome, <%= user.getName() %> </h2>

<% if(!isProfileComplete){ %>
<!-- Show form -->
<form action="DonorProfileServlet">
    <label>Blood Group</label>
    <input type="text" name="bloodGroup" required>

    <label>Location</label>
    <input type="text" name="location" required>

    <label>Availability</label>
    <select name="availability" required>
        <option value="Available">Available</option>
        <option value="Not Available">Not Available</option>
    </select>

    <input type="submit" value="Save">
</form>

<% } else { %>
<!-- Show donor summary -->
<div class="summary-box">
    <strong>Profile Summary:</strong><br/><br/>
    <b>Blood Group:</b> <%= donorDetails.getBloodGroup() %><br/>
    <b>Location:</b> <%= donorDetails.getLocation() %><br/>
    <b>Availability:</b> <%= donorDetails.getAvailability() %>
</div>

<form action="viewRequestsDonor.jsp">
    <input type="hidden" name="donorId" value="<%= donorDetails.getDonorId() %>">
    <button type="submit">View Requests Received</button>
</form>

<form action="LogoutServlet">
    <button type="submit">Logout</button>
</form>
<% } %>

</body>
</html>
