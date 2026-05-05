<%@ page language="java" contentType="text/html; charset=UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <title>Update Student</title>

    <!-- Bootstrap CDN -->
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">

    <style>
        body {
            background: linear-gradient(to right, #eef2f3, #dfe9f3);
        }
        .card-custom {
            max-width: 600px;
            width: 100%;
            border-radius: 15px;
        }
    </style>
</head>

<body>

<div class="container d-flex align-items-center justify-content-center vh-100">

    <div class="card shadow-lg p-4 card-custom">

        <h3 class="text-center text-warning mb-4">Update Student</h3>

        <form action="updateStudent" method="post">

            <!-- 🔥 ID field (important for update) -->
            <div class="mb-3">
                <label class="form-label">Student ID</label>
                <input type="number" name="sid" class="form-control" placeholder="Enter Student ID" required>
            </div>

            <div class="row">
                <div class="col-md-6 mb-3">
                    <label class="form-label">Student Name</label>
                    <input type="text" name="sname" class="form-control" placeholder="Enter name">
                </div>

                <div class="col-md-6 mb-3">
                    <label class="form-label">Age</label>
                    <input type="number" name="sage" class="form-control" placeholder="Enter age">
                </div>
            </div>

            <div class="row">
                <div class="col-md-6 mb-3">
                    <label class="form-label">Class</label>
                    <select name="sclass" class="form-select">
                        <option value="">Select Class</option>
                        <option>FY</option>
                        <option>SY</option>
                        <option>TY</option>
                    </select>
                </div>

                <div class="col-md-6 mb-3">
                    <label class="form-label">Marks</label>
                    <input type="number" step="0.01" name="smark" class="form-control" placeholder="Enter marks">
                </div>
            </div>

            <div class="d-grid mt-3">
                <button type="submit" class="btn btn-warning">Update Student</button>
            </div>

        </form>

    </div>

</div>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>

</body>
</html>