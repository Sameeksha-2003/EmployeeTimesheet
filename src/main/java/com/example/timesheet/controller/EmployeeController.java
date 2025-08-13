
package com.example.timesheet.controller;
import com.example.timesheet.dto.EmployeeHoursDto;
import com.example.timesheet.dto.ProjectEmployeeDto;
import com.example.timesheet.dto.EmployeeSearchDto;
import com.example.timesheet.service.EmployeeService;
import org.springframework.web.bind.annotation.*;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Page;
import jakarta.validation.constraints.Min;
import java.util.List;
import org.springframework.data.web.PageableDefault;

@RestController
@RequestMapping("/api/employees")
public class EmployeeController {
    private final EmployeeService service;
    public EmployeeController(EmployeeService s){this.service=s;}

    @GetMapping("/hours") // old: /hours-report
    public Page<EmployeeHoursDto> hoursReport(Pageable pageable){
        return service.getEmployeeHours(pageable);
    }

    @GetMapping("/project-workload")
    public List<ProjectEmployeeDto> projectWorkload(@RequestParam Long projectId, @RequestParam @Min(0) Double minHours){
        return service.employeesWorkedOnProject(projectId, minHours);
    }

    @GetMapping("/search")
    public Page<EmployeeSearchDto> search(@RequestParam(required=false) String name,
                                          @RequestParam(required=false) String department,
                                          @RequestParam(required=false) Double minSalary,
                                          @RequestParam(required=false) Double maxSalary,
                                          @RequestParam(required=false) Integer minProjectCount,
                                          @RequestParam(required=false) Double minHours,
                                          @PageableDefault(size=10) Pageable pageable){
        return service.searchEmployees(name, department, minSalary, maxSalary, minProjectCount, minHours, pageable);
    }
}
