
package com.example.timesheet.service;
import com.example.timesheet.dto.DepartmentSummaryDto;
import com.example.timesheet.repository.TimesheetRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class DepartmentService {
    private final TimesheetRepository timesheetRepository;
    public DepartmentService(TimesheetRepository tr){this.timesheetRepository=tr;}

    public List<DepartmentSummaryDto> getDepartmentSummary(){
        List<Object[]> rows = timesheetRepository.departmentSummaryNative();
        return rows.stream().map(r -> new DepartmentSummaryDto((String)r[0], ((Number)r[1]).doubleValue(), ((Number)r[2]).doubleValue())).collect(Collectors.toList());
    }
}
