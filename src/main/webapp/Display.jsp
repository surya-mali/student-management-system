<%@ page import="java.util.*, com.studentmanagementsystem.student.Student" %>
<!DOCTYPE html>
<html>
<head>
    <title>Display Students</title>

    <!-- Bootstrap CDN -->
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">

    <style>
        body {
            background: #f4f6f9;
        }
    </style>
</head>

<body>

<!--Navbar -->
<nav class="navbar navbar-dark bg-primary">
    <div class="container-fluid">
        <span class="navbar-brand">Student Management System</span>
    </div>
</nav>

<div class="container mt-5">

    <h2 class="text-center mb-4">Student List</h2>

    <table class="table table-bordered table-striped text-center shadow">

        <thead class="table-dark">
            <tr>
                <th>ID</th>
                <th>Name</th>
                <th>Age</th>
                <th>Class</th>
                <th>Marks</th>
            </tr>
        </thead>

        <tbody>
        <%
            List<Student> list = (List<Student>) request.getAttribute("studentList");

            if(list != null && !list.isEmpty()){
                for(Student s : list){
        %>
            <tr>
                <td><%= s.getSid() %></td>
                <td><%= s.getSname() %></td>
                <td><%= s.getSage() %></td>
                <td><%= s.getSclass() %></td>
                <td><%= s.getSmark() %></td>
            </tr>
        <%
                }
            } else {
        %>
            <tr>
                <td colspan="5" class="text-danger">No Students Found</td>
            </tr>
        <%
            }
        %>
        </tbody>

    </table>

    <!--  Back Button -->
    <div class="text-center mt-3">
        <a href="index.jsp" class="btn btn-secondary">Back to Home</a>
    </div>

</div>

</body>
</html>