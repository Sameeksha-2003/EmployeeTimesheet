
package com.example.timesheet.dto;
import java.util.List;
public class EmployeeSearchDto {
    private Long id;
    private String name;
    private String email;
    private String department;
    private Double salary;
    private Integer projectCount;
    private Double totalHours;

    public EmployeeSearchDto(Long id, String name, String email, String department, Double salary, Integer projectCount, Double totalHours){
        this.id=id; this.name=name; this.email=email; this.department=department; this.salary=salary; this.projectCount=projectCount; this.totalHours=totalHours;
    }
    // getters
    public Long getId(){return id;}
    public String getName(){return name;}
    public String getEmail(){return email;}
    public String getDepartment(){return department;}
    public Double getSalary(){return salary;}
    public Integer getProjectCount(){return projectCount;}
    public Double getTotalHours(){return totalHours;}
}
