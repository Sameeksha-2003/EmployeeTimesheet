
# Employee–Department–Project–Timesheet API (MySQL)

This build is configured to use your MySQL database named `timesheet`.

Database settings (application.properties):
- URL: jdbc:mysql://localhost:3306/timesheet
- Username: root
- Password: Sameeksha123456789#

Before running, ensure MySQL is running and the `timesheet` database exists.

Run with Java 17+ and Maven:

1. mvn spring-boot:run
2. API examples:
   - GET /api/employees/hours-report?page=0&size=10
   - GET /api/employees/project-workload?projectId=1&minHours=10
   - GET /api/departments/summary
   - GET /api/projects/active
   - GET /api/employees/search?name=Emp&minSalary=30000&page=0&size=10

Notes:
- JPA will create tables (`spring.jpa.hibernate.ddl-auto=create`) and then data.sql will insert sample data.
- If you prefer `update` instead of `create`, change application.properties.
