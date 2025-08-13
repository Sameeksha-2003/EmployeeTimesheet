package com.example.timesheet.service;

import com.example.timesheet.dto.ProjectEmployeeDto;
import com.example.timesheet.model.Employee;
import com.example.timesheet.model.Project;
import com.example.timesheet.model.Timesheet;
import com.example.timesheet.repository.ProjectRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ProjectService {
    private final ProjectRepository repo;

    public ProjectService(ProjectRepository repo) {
        this.repo = repo;
    }

    public List<Project> getActiveProjects() {
        return repo.findActiveProjects(LocalDate.now());
    }

    public List<ProjectEmployeeDto> employeesWorkedOnProject(Long projectId, Double minHours) {
        // Fetch the project with employees and their timesheets
        Project project = repo.findById(projectId)
                .orElseThrow(() -> new RuntimeException("Project not found"));

        LocalDate oneMonthAgo = LocalDate.now().minusMonths(1);

        return project.getEmployees().stream()
                .map(emp -> {
                    double totalHours = emp.getTimesheets().stream()
                            .filter(ts -> ts.getProject().getId().equals(projectId))
                            .filter(ts -> ts.getDate().isAfter(oneMonthAgo))
                            .mapToDouble(Timesheet::getHoursWorked)
                            .sum();
                    return new ProjectEmployeeDto(emp.getId(), emp.getName(), totalHours);
                })
                .filter(dto -> dto.getTotalHours() > minHours)
                .collect(Collectors.toList());
    }
}
