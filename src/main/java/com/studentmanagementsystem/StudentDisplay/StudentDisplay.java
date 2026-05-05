package com.studentmanagementsystem.StudentDisplay;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.studentmanagementsystem.DB.Dbconnection;
import com.studentmanagementsystem.student.Student;

public class StudentDisplay{

	public List<Student> getAllStudents() {

        List<Student> list = new ArrayList<>();

        try {
            Connection con = Dbconnection.getConnection();

            String sql ="select* from student";

            PreparedStatement ps = con.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                Student s = new Student();

                s.setSid(rs.getInt("sid"));
                s.setSname(rs.getString("sname"));
                s.setSage(rs.getInt("sage"));
                s.setSclass(rs.getString("sclass"));
                s.setSmark(rs.getDouble("smark"));

                list.add(s);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }
}