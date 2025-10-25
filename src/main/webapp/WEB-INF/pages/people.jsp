<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<html>
<head>
    <title>People List</title>
    <style>
        body {
            font-family: 'Segoe UI', sans-serif;
            background: linear-gradient(to right, #4facfe, #00f2fe);
            color: #333;
            padding: 20px;
        }

        h2 {
            text-align: center;
            color: #fff;
        }

        table {
            width: 90%;
            margin: auto;
            border-collapse: collapse;
            background-color: #ffffff;
            box-shadow: 0 4px 8px rgba(0, 0, 0, 0.2);
        }

        th, td {
            padding: 12px 15px;
            border-bottom: 1px solid #ddd;
            text-align: center;
        }

        th {
            background-color: #007bff;
            color: white;
        }

        tr:hover {
            background-color: #f1f1f1;
        }
    </style>
</head>
<body>

<h2>People List from Excel</h2>

<table>
    <thead>
    <tr>
        <th>First Name</th>
        <th>Last Name</th>
        <th>Gender</th>
        <th>Country</th>
        <th>Age</th>
        <th>Date</th>
        <th>ID</th>
    </tr>
    </thead>
    <tbody>
    <c:forEach var="person" items="${people}">
        <tr>
            <td><c:out value="${person.firstName}" /></td>
            <td><c:out value="${person.lastName}" /></td>
            <td><c:out value="${person.gender}" /></td>
            <td><c:out value="${person.country}" /></td>
            <td><c:out value="${person.age}" /></td>
            <td><c:out value="${person.date}" /></td>
            <td><c:out value="${person.id}" /></td>
        </tr>
    </c:forEach>
    </tbody>
</table>

</body>
</html>
