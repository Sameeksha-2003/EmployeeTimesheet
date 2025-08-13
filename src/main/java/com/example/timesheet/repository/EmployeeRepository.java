
package com.example.timesheet.repository;
import com.example.timesheet.model.Employee;
import com.example.timesheet.dto.EmployeeHoursDto;
import com.example.timesheet.dto.ProjectEmployeeDto;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import java.time.LocalDate;
import java.util.List;
import org.springframework.stereotype.Repository;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Long>, EmployeeRepositoryCustom {
    // Employee Hours Report using JPQL join and aggregation
    @Query("SELECT new com.example.timesheet.dto.EmployeeHoursDto(e.id, e.name, d.name, COALESCE(SUM(t.hoursWorked),0), e.salary) " +
           "FROM Employee e LEFT JOIN e.department d LEFT JOIN e.timesheets t " +
           "GROUP BY e.id, e.name, d.name, e.salary")
    Page<EmployeeHoursDto> fetchEmployeeHours(Pageable pageable);

    // Employees who worked more than X hours on a project since date
    @Query("SELECT new com.example.timesheet.dto.ProjectEmployeeDto(e.id, e.name, SUM(t.hoursWorked)) " +
           "FROM Timesheet t JOIN t.employee e JOIN t.project p " +
           "WHERE p.id = :projectId AND t.date >= :fromDate " +
           "GROUP BY e.id, e.name HAVING SUM(t.hoursWorked) > :minHours")
    List<ProjectEmployeeDto> employeesWorkedOnProject(@Param("projectId") Long projectId, @Param("fromDate") LocalDate fromDate, @Param("minHours") Double minHours);
}

