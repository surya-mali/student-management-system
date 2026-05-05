package com.studentmanagementsystem.StudentDisplay;

import java.io.IOException;
import java.util.List;

import com.studentmanagementsystem.student.Student;
import com.studentmanagementsystem.StudentDisplay.StudentDisplay;  // ✅ IMPORT

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/Display")
public class StudentDisplayServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        StudentDisplay dao = new StudentDisplay();
     
        List<Student> list = dao.getAllStudents();
        System.out.println("LIST SIZE = " + list.size());
        request.setAttribute("studentList", list);

        request.getRequestDispatcher("/Display.jsp").forward(request, response);
    }
}