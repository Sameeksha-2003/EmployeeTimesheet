
package com.example.timesheet.repository;
import com.example.timesheet.model.Timesheet;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import com.example.timesheet.dto.DepartmentSummaryDto;
import java.util.List;

public interface TimesheetRepository extends JpaRepository<Timesheet, Long> {

    // native query example for department summary (uses joins & aggregation)
    @Query(value = "SELECT d.name as departmentName, COALESCE(SUM(e.salary),0) as totalSalary, COALESCE(SUM(t.hours_worked),0) as totalHours " +
                   "FROM department d " +
                   "LEFT JOIN employee e ON e.department_id = d.id " +
                   "LEFT JOIN timesheet t ON t.employee_id = e.id " +
                   "GROUP BY d.name", nativeQuery = true)
    List<Object[]> departmentSummaryNative();
}
