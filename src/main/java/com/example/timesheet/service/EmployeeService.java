
package com.example.timesheet.service;
import com.example.timesheet.dto.EmployeeHoursDto;
import com.example.timesheet.dto.ProjectEmployeeDto;
import com.example.timesheet.dto.EmployeeSearchDto;
import com.example.timesheet.model.Employee;
import com.example.timesheet.repository.EmployeeRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import java.time.LocalDate;
import java.time.temporal.TemporalAdjusters;
import java.util.List;

@Service
public class EmployeeService {

    private final EmployeeRepository employeeRepository;

    public EmployeeService(EmployeeRepository employeeRepository){
        this.employeeRepository = employeeRepository;
    }

    @Transactional
    public void updateSalary(Long id, double salary) {
        Employee emp = employeeRepository.findById(id).orElseThrow(() -> new RuntimeException("Employee not found"));
        emp.setSalary(salary);
        employeeRepository.save(emp);
    }

    @Transactional
    public void updateEmployee(Long id, String newName) {
        Employee emp = employeeRepository.findById(id).orElseThrow(() -> new RuntimeException("Employee not found"));
        emp.setName(newName);
        employeeRepository.save(emp);
    }

    public Page<EmployeeHoursDto> getEmployeeHours(Pageable pageable){
        return employeeRepository.fetchEmployeeHours(pageable);
    }

    public List<ProjectEmployeeDto> employeesWorkedOnProject(Long projectId, Double minHours){
        LocalDate fromDate = LocalDate.now().minusMonths(1).with(TemporalAdjusters.firstDayOfMonth());
        return employeeRepository.employeesWorkedOnProject(projectId, fromDate, minHours);
    }

    public Page<EmployeeSearchDto> searchEmployees(String name, String department, Double minSalary, Double maxSalary, Integer minProjectCount, Double minHours, Pageable pageable){
        return employeeRepository.searchEmployees(name, department, minSalary, maxSalary, minProjectCount, minHours, pageable);
    }
}
