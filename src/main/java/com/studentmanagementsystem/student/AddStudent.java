package com.studentmanagementsystem.student;

import java.sql.Connection;
import java.sql.PreparedStatement;

import com.studentmanagementsystem.DB.Dbconnection;

public class AddStudent {

    public boolean addStudent(String name, int age, String sclass, double marks) {

        boolean status = false;

        try {
            Connection con = Dbconnection.getConnection();

            String sql = "INSERT INTO student (sname, sage, sclass, smark) VALUES (?, ?, ?, ?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, name);
            ps.setInt(2, age);
            ps.setString(3, sclass);
            ps.setDouble(4, marks);

            // 🔥 IMPORTANT CHANGE
            int rows = ps.executeUpdate();

            if (rows > 0) {
                status = true;   // ✅ FIX
            }

            System.out.println("Rows inserted: " + rows);

        } catch (Exception e) {
            e.printStackTrace();
        }

        return status;
    }
}