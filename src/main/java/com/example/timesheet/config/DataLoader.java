
package com.example.timesheet.config;
import com.example.timesheet.model.*;
import com.example.timesheet.repository.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import java.time.LocalDate;
import java.util.*;

@Component
public class DataLoader implements CommandLineRunner {

    private final DepartmentRepository departmentRepository;
    private final EmployeeRepository employeeRepository;
    private final ProjectRepository projectRepository;
    private final TimesheetRepository timesheetRepository;

    public DataLoader(DepartmentRepository d, EmployeeRepository e, ProjectRepository p, TimesheetRepository t){
        this.departmentRepository=d; this.employeeRepository=e; this.projectRepository=p; this.timesheetRepository=t;
    }

    @Override
    public void run(String... args) throws Exception {
        if(departmentRepository.count()>0) return;
        List<Department> depts = new ArrayList<>();
        for(int i=1;i<=5;i++){
            Department d = new Department();
            d.setName("Dept-"+i); d.setLocation("Loc-"+i);
            depts.add(d);
        }
        departmentRepository.saveAll(depts);

        List<Project> projects=new ArrayList<>();
        for(int i=1;i<=10;i++){
            Project p = new Project(); p.setName("Project-"+i);
            p.setStartDate(LocalDate.now().minusDays(30+i));
            p.setEndDate(LocalDate.now().plusDays(i*10));
            projects.add(p);
        }
        projectRepository.saveAll(projects);

        List<Employee> emps=new ArrayList<>();
        Random rnd = new Random(42);
        for(int i=1;i<=20;i++){
            Employee e = new Employee();
            e.setName("Employee-"+i);
            e.setEmail("employee"+i+"@example.com");
            e.setSalary(30000.0 + rnd.nextInt(70000));
            e.setDepartment(depts.get(rnd.nextInt(depts.size())));
            emps.add(e);
        }
        employeeRepository.saveAll(emps);

        // assign some projects (many-to-many)
        for(Employee e: emps){
            Set<Project> assigned = new HashSet<>();
            int count = 1 + rnd.nextInt(4);
            for(int k=0;k<count;k++) assigned.add(projects.get(rnd.nextInt(projects.size())));
            e.setProjects(assigned);
        }
        employeeRepository.saveAll(emps);

        // create 120 timesheet entries
        List<Timesheet> ts = new ArrayList<>();
        for(int i=0;i<120;i++){
            Timesheet t = new Timesheet();
            Employee e = emps.get(rnd.nextInt(emps.size()));
            Project p = projects.get(rnd.nextInt(projects.size()));
            t.setEmployee(e); t.setProject(p);
            t.setDate(LocalDate.now().minusDays(rnd.nextInt(60)));
            t.setHoursWorked(1.0 + rnd.nextInt(8));
            ts.add(t);
        }
        timesheetRepository.saveAll(ts);
        System.out.println("Seeded sample data: depts="+depts.size()+" emps="+emps.size()+" projects="+projects.size()+" timesheets="+ts.size());
    }
}
