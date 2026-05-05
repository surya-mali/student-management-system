package com.studentmanagementsystem.student;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/updateStudent")
public class UpdateStudentServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        int id = Integer.parseInt(request.getParameter("sid"));
        String name = request.getParameter("sname");
        int age = Integer.parseInt(request.getParameter("sage"));
        String sclass = request.getParameter("sclass");
        double marks = Double.parseDouble(request.getParameter("smark"));

        // DAO object
        UpdateStudent dao = new UpdateStudent();

        boolean result = dao.updateStudent(id, name, age, sclass, marks);

        if(result){
            response.sendRedirect("index.jsp?msg=updated");
        } else {
            response.sendRedirect("index.jsp?msg=error");
        }
    }
}