
package com.example.timesheet.controller;
import com.example.timesheet.dto.DepartmentSummaryDto;
import com.example.timesheet.service.DepartmentService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/departments")
public class DepartmentController {
    private final DepartmentService service;
    public DepartmentController(DepartmentService s){this.service=s;}

    @GetMapping("/summary")
    public List<DepartmentSummaryDto> summary(){ return service.getDepartmentSummary(); }
}
