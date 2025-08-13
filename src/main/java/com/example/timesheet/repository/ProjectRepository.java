
package com.example.timesheet.repository;
import com.example.timesheet.model.Project;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import java.time.LocalDate;
import java.util.List;

public interface ProjectRepository extends JpaRepository<Project, Long> {
    @Query("SELECT p FROM Project p WHERE p.endDate >= :today")
    List<Project> findActiveProjects(LocalDate today);
}
