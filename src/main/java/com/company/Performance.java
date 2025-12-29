package com.company;

public class Performance {
    private int performanceId;
    private int employeeId;
    private String month;
    private int performanceScore;
    private int attendancePercentage;

    public Performance() {}

    public Performance(int employeeId, String month, int performanceScore, int attendancePercentage) {
        this.employeeId = employeeId;
        this.month = month;
        this.performanceScore = performanceScore;
        this.attendancePercentage = attendancePercentage;
    }

    public Performance(int performanceId, int employeeId, String month, int performanceScore, int attendancePercentage) {
        this.performanceId = performanceId;
        this.employeeId = employeeId;
        this.month = month;
        this.performanceScore = performanceScore;
        this.attendancePercentage = attendancePercentage;
    }

    public int getPerformanceId() { return performanceId; }
    public int getEmployeeId() { return employeeId; }
    public String getMonth() { return month; }
    public int getPerformanceScore() { return performanceScore; }
    public int getAttendancePercentage() { return attendancePercentage; }

    public void setPerformanceId(int performanceId) { this.performanceId = performanceId; }
    public void setEmployeeId(int employeeId) { this.employeeId = employeeId; }
    public void setMonth(String month) { this.month = month; }
    public void setPerformanceScore(int performanceScore) { this.performanceScore = performanceScore; }
    public void setAttendancePercentage(int attendancePercentage) { this.attendancePercentage = attendancePercentage; }

    @Override
    public String toString() {
        return performanceId + " | EmpID: " + employeeId + " | " + month + " | Score: " + performanceScore + " | Attendance: " + attendancePercentage;
    }
}
