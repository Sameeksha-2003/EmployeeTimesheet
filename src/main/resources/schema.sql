
DROP TABLE IF EXISTS timesheet;
DROP TABLE IF EXISTS employee_projects;
DROP TABLE IF EXISTS project;
DROP TABLE IF EXISTS employee;
DROP TABLE IF EXISTS department;

CREATE TABLE department (
  id BIGINT AUTO_INCREMENT PRIMARY KEY,
  name VARCHAR(255),
  location VARCHAR(255)
);

CREATE TABLE employee (
  id BIGINT AUTO_INCREMENT PRIMARY KEY,
  name VARCHAR(255),
  email VARCHAR(255),
  salary DOUBLE,
  department_id BIGINT,
  CONSTRAINT fk_emp_dept FOREIGN KEY (department_id) REFERENCES department(id)
);

CREATE TABLE project (
  id BIGINT AUTO_INCREMENT PRIMARY KEY,
  name VARCHAR(255),
  start_date DATE,
  end_date DATE
);

CREATE TABLE employee_projects (
  employee_id BIGINT,
  project_id BIGINT,
  assigned_date DATE,
  PRIMARY KEY (employee_id, project_id),
  CONSTRAINT fk_ep_emp FOREIGN KEY (employee_id) REFERENCES employee(id),
  CONSTRAINT fk_ep_proj FOREIGN KEY (project_id) REFERENCES project(id)
);

CREATE TABLE timesheet (
  id BIGINT AUTO_INCREMENT PRIMARY KEY,
  employee_id BIGINT,
  project_id BIGINT,
  date DATE,
  hours_worked DOUBLE,
  CONSTRAINT fk_ts_emp FOREIGN KEY (employee_id) REFERENCES employee(id),
  CONSTRAINT fk_ts_proj FOREIGN KEY (project_id) REFERENCES project(id)
);
