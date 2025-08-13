
package com.example.timesheet.model;
import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
public class Timesheet {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne @JoinColumn(name = "employee_id")
    private Employee employee;

    @ManyToOne @JoinColumn(name = "project_id")
    private Project project;

    private LocalDate date;
    private Double hoursWorked;

    // getters/setters
    public Long getId(){return id;}
    public void setId(Long id){this.id=id;}
    public Employee getEmployee(){return employee;}
    public void setEmployee(Employee e){this.employee=e;}
    public Project getProject(){return project;}
    public void setProject(Project p){this.project=p;}
    public LocalDate getDate(){return date;}
    public void setDate(LocalDate d){this.date=d;}
    public Double getHoursWorked(){return hoursWorked;}
    public void setHoursWorked(Double h){this.hoursWorked=h;}
}
