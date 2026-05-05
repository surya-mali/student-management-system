package com.studentmanagementsystem.student;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/addStudent")
public class addStudentServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String name = request.getParameter("sname");
        int age = Integer.parseInt(request.getParameter("sage"));
        String sclass = request.getParameter("sclass");
        double marks = Double.parseDouble(request.getParameter("smark"));

        // 2. DAO object
        AddStudent add = new AddStudent();

        // 3. Method call (boolean result घे)
        boolean result = add.addStudent(name, age, sclass, marks);

        // 4. Redirect with message
        if (result) {
            response.sendRedirect("index.jsp?msg=success");   // ✅ popup येईल
        } else {
            response.sendRedirect("index.jsp?msg=error");     // ❌ error popup
        }
    }
}