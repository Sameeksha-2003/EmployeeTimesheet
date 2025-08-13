package com.example.timesheet.dto;

public class ProjectEmployeeDto {
    private Long employeeId;
    private String employeeName;
    private Double totalHours;

    public ProjectEmployeeDto(Long employeeId, String employeeName, Double totalHours) {
        this.employeeId = employeeId;
        this.employeeName = employeeName;
        this.totalHours = totalHours;
    }

    public Long getEmployeeId() {
        return employeeId;
    }

    public String getEmployeeName() {
        return employeeName;
    }

    public Double getTotalHours() {
        return totalHours;
    }
}
