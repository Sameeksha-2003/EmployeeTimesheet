
package com.example.timesheet.repository;
import com.example.timesheet.model.Department;
import org.springframework.data.jpa.repository.JpaRepository;
public interface DepartmentRepository extends JpaRepository<Department, Long> { }
