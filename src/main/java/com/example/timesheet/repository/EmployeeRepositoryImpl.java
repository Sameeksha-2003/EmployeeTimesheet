
package com.example.timesheet.repository;
import com.example.timesheet.dto.EmployeeSearchDto;
import com.example.timesheet.model.Employee;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.criteria.*;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class EmployeeRepositoryImpl implements EmployeeRepositoryCustom {
    @PersistenceContext
    private EntityManager em;

    @Override
    public Page<EmployeeSearchDto> searchEmployees(String name, String department, Double minSalary, Double maxSalary, Integer minProjectCount, Double minHours, Pageable pageable){
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<EmployeeSearchDto> cq = cb.createQuery(EmployeeSearchDto.class);
        Root<Employee> emp = cq.from(Employee.class);
        Join<Object,Object> dept = emp.join("department", JoinType.LEFT);
        Join<Object,Object> projects = emp.joinSet("projects", JoinType.LEFT);
        Join<Object,Object> timesheets = emp.joinList("timesheets", JoinType.LEFT);

        // selections with aggregates
        cq.groupBy(emp.get("id"));
        Expression<Long> projCount = cb.countDistinct(projects.get("id"));
        Expression<Double> totalHours = cb.coalesce(cb.sum(timesheets.get("hoursWorked")), 0.0);

        cq.multiselect(
            emp.get("id").as(Long.class),
            emp.get("name").as(String.class),
            emp.get("email").as(String.class),
            dept.get("name").as(String.class),
            emp.get("salary").as(Double.class),
            projCount.as(Integer.class),
            totalHours.as(Double.class)
        );

        List<Predicate> predicates = new ArrayList<>();
        if(name!=null && !name.isBlank()){
            predicates.add(cb.like(cb.lower(emp.get("name")), "%"+name.toLowerCase()+"%"));
        }
        if(department!=null && !department.isBlank()){
            predicates.add(cb.equal(cb.lower(dept.get("name")), department.toLowerCase()));
        }
        if(minSalary!=null){
            predicates.add(cb.ge(emp.get("salary"), minSalary));
        }
        if(maxSalary!=null){
            predicates.add(cb.le(emp.get("salary"), maxSalary));
        }
        if(minProjectCount!=null){
            predicates.add(cb.ge(projCount, minProjectCount));
        }
        if(minHours!=null){
            predicates.add(cb.ge(totalHours, minHours));
        }

        if(!predicates.isEmpty()) cq.where(predicates.toArray(new Predicate[0]));

        // order/pagination
        var query = em.createQuery(cq);
        int total = query.getResultList().size();
        query.setFirstResult((int)pageable.getOffset());
        query.setMaxResults(pageable.getPageSize());
        List<EmployeeSearchDto> results = query.getResultList();

        return new PageImpl<>(results, pageable, total);
    }
}
