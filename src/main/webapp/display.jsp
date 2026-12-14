
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8" import="java.util.ArrayList" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Patient Records</title>

<style>

* {
    margin: 0;
    padding: 0;
    box-sizing: border-box;
    font-family: Arial, sans-serif;
}

body {
    background: linear-gradient(135deg, #e0f2fe, #c7d2fe);
    min-height: 100vh;
    padding: 35px 20px;
}

.container {
    max-width: 1200px;
    margin: auto;
    background: white;
    padding: 30px;
    border-radius: 15px;
    box-shadow: 0 10px 30px rgba(0,0,0,0.15);
}

h1 {
    text-align: center;
    color: #1e3a8a;
    margin-bottom: 25px;
}

.table-container {
    overflow-x: auto;
}

table {
    width: 100%;
    border-collapse: collapse;
    min-width: 1100px;
}

th, td {
    padding: 12px;
    border: 1px solid #ddd;
    text-align: left;
    font-size: 13px;
}

th {
    background: #2563eb;
    color: white;
}

tr:nth-child(even) {
    background: #f1f5f9;
}

tr:hover {
    background: #dbeafe;
}

.back-btn {
    display: inline-block;
    margin-top: 25px;
    padding: 12px 20px;
    background: #2563eb;
    color: white;
    text-decoration: none;
    border-radius: 7px;
}

.back-btn:hover {
    background: #1d4ed8;
}

.empty {
    text-align: center;
    padding: 20px;
    color: #777;
}

</style>
</head>

<body>

<div class="container">

    <h1>Registered Patient Records</h1>

    <div class="table-container">

        <table>

            <tr>
                <th>Patient ID</th>
                <th>Patient Name</th>
                <th>Email</th>
                <th>Phone</th>
                <th>Gender</th>
                <th>DOB</th>
                <th>Blood Group</th>
                <th>Address</th>
                <th>Disease</th>
                <th>Doctor Name</th>
                <th>Department</th>
                <th>Admission Date</th>
            </tr>

            <%
                ArrayList<ArrayList<String>> patients =
                    (ArrayList<ArrayList<String>>) request.getAttribute("patients");

                if (patients != null && !patients.isEmpty()) {

                    for (ArrayList<String> patient : patients) {
            %>

            <tr>

                <% for (String value : patient) { %>

                    <td><%= value == null ? "" : value %></td>

                <% } %>

            </tr>

            <%
                    }

                } else {
            %>

            <tr>
                <td colspan="12" class="empty">
                    No patient records found.
                </td>
            </tr>

            <%
                }
            %>

        </table>

    </div>

    <a href="index.html" class="back-btn">Back to Registration</a>

</div>

</body>
</html>
