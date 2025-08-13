
package com.example.timesheet.dto;
public class EmployeeHoursDto {
    private Long employeeId;
    private String employeeName;
    private String departmentName;
    private Double totalHours;
    private Double salary;

    public EmployeeHoursDto(Long employeeId, String employeeName, String departmentName, Double totalHours, Double salary){
        this.employeeId=employeeId; this.employeeName=employeeName; this.departmentName=departmentName; this.totalHours=totalHours; this.salary=salary;
    }
    // getters
    public Long getEmployeeId(){return employeeId;}
    public String getEmployeeName(){return employeeName;}
    public String getDepartmentName(){return departmentName;}
    public Double getTotalHours(){return totalHours;}
    public Double getSalary(){return salary;}
}
