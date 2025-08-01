<%@ page import="com.model.BloodDonorDetails" %>
<%@ page import="com.dao.BloodDonorDao" %>
<%@ page import="com.dao.BloodDonorDaoImpl" %>
<%@ page import="com.dto.SearchDonorDTO" %>
<%@ page import="java.util.*" %>

<!DOCTYPE html>
<html>
<head>
    <title>All Donors</title>
    <style>
        body {
            background-color: #121212;
            color: #e0e0e0;
            font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
            padding: 40px;
            text-align: center;
        }
        table {
            width: 90%;
            margin: 0 auto;
            border-collapse: collapse;
            background-color: #1e1e1e;
            border-radius: 10px;
            overflow: hidden;
            box-shadow: 0 0 10px #000;
        }
        th, td {
            padding: 12px 18px;
            border-bottom: 1px solid #333;
        }
        th {
            background-color: #272727;
            color: #ff4d4d;
            font-size: 18px;
        }
        tr:hover {
            background-color: #333333;
        }
        a {
            display: inline-block;
            margin-top: 30px;
            padding: 10px 20px;
            text-decoration: none;
            background-color: #ff4d4d;
            color: white;
            border-radius: 6px;
            transition: background-color 0.3s ease;
        }
        a:hover {
            background-color: #e60000;
        }
    </style>
</head>
<body>
    <%
        BloodDonorDao bloodDonorDao = new BloodDonorDaoImpl();
        List<SearchDonorDTO> donorsList = bloodDonorDao.allDonors();
    %>

    <h1>All Donors</h1>
    <table>
        <tr>
            <th>Donor ID</th>
            <th>Donor Name</th>
            <th>Blood Group</th>
            <th>Location</th>
            <th>Availability</th>
        </tr>
        <% for(SearchDonorDTO donor : donorsList) { %>
        <tr>
            <td><%= donor.getDonorId() %></td>
            <td><%= donor.getDonorName() %></td>
            <td><%= donor.getBloodGroup() %></td>
            <td><%= donor.getLocation() %></td>
            <td><%= donor.getAvailability() %></td>
        </tr>
        <% } %>
    </table>

    <a href="adminHome.jsp">Go Back Home</a>
</body>
</html>
