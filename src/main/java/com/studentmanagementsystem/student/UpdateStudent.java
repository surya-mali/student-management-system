package com.studentmanagementsystem.student;
import java.sql.Connection;
import java.sql.PreparedStatement;

import com.studentmanagementsystem.DB.Dbconnection;

public class UpdateStudent {

    public boolean updateStudent(int id, String name, int age, String sclass, double marks) {

        boolean status = false;

        try {
            Connection con = Dbconnection.getConnection();

            String sql = "UPDATE student SET sname=?, sage=?, sclass=?, smark=? WHERE sid=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, name);
            ps.setInt(2, age);
            ps.setString(3, sclass);
            ps.setDouble(4, marks);
            ps.setInt(5, id);

            int rows = ps.executeUpdate();

            if(rows > 0){
                status = true;
            }

            System.out.println("Rows updated: " + rows);

        } catch (Exception e) {
            e.printStackTrace();
        }

        return status;
    }
}