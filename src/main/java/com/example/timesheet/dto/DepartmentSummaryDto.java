
package com.example.timesheet.dto;
public class DepartmentSummaryDto {
    private String departmentName;
    private Double totalSalary;
    private Double totalHours;
    public DepartmentSummaryDto(String dept, Double totalSalary, Double totalHours){this.departmentName=dept;this.totalSalary=totalSalary;this.totalHours=totalHours;}
    public String getDepartmentName(){return departmentName;}
    public Double getTotalSalary(){return totalSalary;}
    public Double getTotalHours(){return totalHours;}
}
