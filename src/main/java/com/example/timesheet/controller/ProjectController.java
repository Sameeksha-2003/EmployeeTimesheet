package com.example.timesheet.controller;

import com.example.timesheet.dto.ProjectEmployeeDto;
import com.example.timesheet.model.Project;
import com.example.timesheet.service.ProjectService;
import jakarta.validation.constraints.Min;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/projects")
public class ProjectController {

    private final ProjectService service;

    public ProjectController(ProjectService s) {
        this.service = s;
    }

    @GetMapping("/active")
    public List<Project> activeProjects() {
        return service.getActiveProjects();
    }

    @GetMapping("/{projectId}/workload")
    public List<ProjectEmployeeDto> projectWorkload(@PathVariable Long projectId,
                                                    @RequestParam @Min(0) Double minHours) {
        return service.employeesWorkedOnProject(projectId, minHours);
    }
}
