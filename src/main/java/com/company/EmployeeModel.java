package com.company;

import java.time.LocalDate;

public class EmployeeModel {   // changed from Employee → EmployeeModel
    private int employeeId;
    private String employeeName;
    private String email;
    private LocalDate joiningDate;
    private int departmentId;

    public EmployeeModel() {}

    public EmployeeModel(String employeeName, String email, LocalDate joiningDate, int departmentId) {
        this.employeeName = employeeName;
        this.email = email;
        this.joiningDate = joiningDate;
        this.departmentId = departmentId;
    }

    public EmployeeModel(int employeeId, String employeeName, String email, LocalDate joiningDate, int departmentId) {
        this.employeeId = employeeId;
        this.employeeName = employeeName;
        this.email = email;
        this.joiningDate = joiningDate;
        this.departmentId = departmentId;
    }

    public int getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(int employeeId) {
        this.employeeId = employeeId;
    }

    public String getEmployeeName() {
        return employeeName;
    }

    public void setEmployeeName(String employeeName) {
        this.employeeName = employeeName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public LocalDate getJoiningDate() {
        return joiningDate;
    }

    public void setJoiningDate(LocalDate joiningDate) {
        this.joiningDate = joiningDate;
    }

    public int getDepartmentId() {
        return departmentId;
    }

    public void setDepartmentId(int departmentId) {
        this.departmentId = departmentId;
    }

    @Override
    public String toString() {
        return "EmployeeModel [ID=" + employeeId + ", Name=" + employeeName + ", Email=" + email +
                ", Joining=" + joiningDate + ", DeptID=" + departmentId + "]";
    }
}
