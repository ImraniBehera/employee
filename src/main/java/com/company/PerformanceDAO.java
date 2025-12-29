package com.company;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PerformanceDAO {

    public void addPerformance(Performance perf) {
        String sql = "INSERT INTO performance (employee_id, month, performance_score, attendance_percentage) VALUES (?,?,?,?)";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, perf.getEmployeeId());
            ps.setString(2, perf.getMonth());
            ps.setInt(3, perf.getPerformanceScore());
            ps.setInt(4, perf.getAttendancePercentage());

            ps.executeUpdate();

        } catch (SQLException e) { e.printStackTrace(); }
    }

    public List<Performance> getAllPerformances() {
        List<Performance> list = new ArrayList<>();
        String sql = "SELECT * FROM performance";
        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                list.add(new Performance(
                        rs.getInt("performance_id"),
                        rs.getInt("employee_id"),
                        rs.getString("month"),
                        rs.getInt("performance_score"),
                        rs.getInt("attendance_percentage")
                ));
            }

        } catch (SQLException e) { e.printStackTrace(); }

        return list;
    }
}
