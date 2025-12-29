package com.company;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class EmployeeDAO {

    public void addEmployee(EmployeeModel emp) {
        String sql = "INSERT INTO employee (employee_name, email, joining_date, department_id) VALUES (?, ?, ?, ?)";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, emp.getEmployeeName());
            ps.setString(2, emp.getEmail());
            ps.setDate(3, Date.valueOf(emp.getJoiningDate()));
            ps.setInt(4, emp.getDepartmentId());

            int rows = ps.executeUpdate();
            System.out.println("Inserted rows: " + rows);

        } catch (SQLException e) { e.printStackTrace(); }
    }

    public EmployeeModel getEmployeeById(int id) {
        String sql = "SELECT * FROM employee WHERE employee_id=?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return new EmployeeModel(
                        rs.getInt("employee_id"),
                        rs.getString("employee_name"),
                        rs.getString("email"),
                        rs.getDate("joining_date").toLocalDate(),
                        rs.getInt("department_id")
                );
            }

        } catch (SQLException e) { e.printStackTrace(); }

        return null;
    }

    public List<EmployeeModel> getAllEmployees() {
        List<EmployeeModel> list = new ArrayList<>();
        String sql = "SELECT * FROM employee";
        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                list.add(new EmployeeModel(
                        rs.getInt("employee_id"),
                        rs.getString("employee_name"),
                        rs.getString("email"),
                        rs.getDate("joining_date").toLocalDate(),
                        rs.getInt("department_id")
                ));
            }

        } catch (SQLException e) { e.printStackTrace(); }

        return list;
    }

    public void updateEmployee(EmployeeModel emp) {
        String sql = "UPDATE employee SET employee_name=?, email=?, joining_date=?, department_id=? WHERE employee_id=?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, emp.getEmployeeName());
            ps.setString(2, emp.getEmail());
            ps.setDate(3, Date.valueOf(emp.getJoiningDate()));
            ps.setInt(4, emp.getDepartmentId());
            ps.setInt(5, emp.getEmployeeId());
            ps.executeUpdate();

        } catch (SQLException e) { e.printStackTrace(); }
    }

    public void deleteEmployee(int id) {
        String sql = "DELETE FROM employee WHERE employee_id=?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.executeUpdate();

        } catch (SQLException e) { e.printStackTrace(); }
    }

    public void getEmployeesWithDepartment() {
        String sql = "SELECT e.employee_id, e.employee_name, d.department_name FROM employee e JOIN department d ON e.department_id=d.department_id";
        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            System.out.println("\n--- Employee with Department ---");
            while (rs.next()) {
                System.out.println(
                        rs.getInt("employee_id") + " | " +
                                rs.getString("employee_name") + " | " +
                                rs.getString("department_name")
                );
            }

        } catch (SQLException e) { e.printStackTrace(); }
    }
}
