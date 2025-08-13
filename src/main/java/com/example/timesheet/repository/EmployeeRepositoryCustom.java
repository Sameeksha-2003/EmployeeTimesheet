
package com.example.timesheet.repository;
import com.example.timesheet.dto.EmployeeSearchDto;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface EmployeeRepositoryCustom {
    Page<EmployeeSearchDto> searchEmployees(String name, String department, Double minSalary, Double maxSalary, Integer minProjectCount, Double minHours, Pageable pageable);
}
