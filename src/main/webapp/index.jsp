<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Student Management System</title>

<!-- Bootstrap CDN -->
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">

<style>
    body {
        background: #f4f6f9;
    }
    .card-hover:hover {
        transform: scale(1.05);
        transition: 0.3s;
    }
</style>
</head>

<body>

<%
String msg = request.getParameter("msg");
%>

<!-- ✅ Toast Popup -->
<div class="position-fixed top-0 end-0 p-3" style="z-index: 11">

    <% if("success".equals(msg)) { %>
        <div id="toastMsg" class="toast text-bg-success show">
            <div class="toast-body">
                ✅ Student Added Successfully
            </div>
        </div>
    <% } else if("updated".equals(msg)) { %>
        <div id="toastMsg" class="toast text-bg-warning show">
            <div class="toast-body">
                ✏️ Student Updated Successfully
            </div>
        </div>
    <% } else if("error".equals(msg)) { %>
        <div id="toastMsg" class="toast text-bg-danger show">
            <div class="toast-body">
                ❌ Operation Failed
            </div>
        </div>
    <% } %>

</div>

<!-- 🔝 Navbar -->
<nav class="navbar navbar-dark bg-primary">
    <div class="container-fluid">
        <span class="navbar-brand mb-0 h1">Student Management System</span>
    </div>
</nav>

<!-- 🎯 Main Dashboard -->
<div class="container mt-5">

    <div class="text-center mb-4">
        <h2>Welcome to Student Management System</h2>
        <p class="text-muted">Manage student records easily</p>
    </div>

    <div class="row g-4">

        <!-- Add Student -->
        <div class="col-md-4">
            <div class="card shadow text-center p-4 card-hover">
                <h4>Add Student</h4>
                <p>Add new student details</p>
                <a href="addStudent.jsp" class="btn btn-success">Go</a>
            </div>
        </div>

        <!-- Update Student -->
        <div class="col-md-4">
            <div class="card shadow text-center p-4 card-hover">
                <h4>Update Student</h4>
                <p>Update existing student data</p>
                <a href="Update.jsp" class="btn btn-warning">Go</a>
            </div>
        </div>

        <!-- Display Student -->
        <div class="col-md-4">
            <div class="card shadow text-center p-4 card-hover">
                <h4>Display Students</h4>
                <p>View all student records</p>
                
                <a href="<%= request.getContextPath() %>/Display.jsp"" class="btn btn-primary">Go</a>
            </div>
        </div>

    </div>

</div>

<!-- Footer -->
<footer class="bg-dark text-white text-center mt-5 p-3">
    © 2026 Student Management System
</footer>

<!-- Bootstrap JS -->
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>

<!-- ⏱️ Auto hide toast -->
<script>
setTimeout(() => {
    let toast = document.getElementById("toastMsg");
    if (toast) {
        toast.style.display = "none";
    }
}, 5000);
</script>

</body>
</html>