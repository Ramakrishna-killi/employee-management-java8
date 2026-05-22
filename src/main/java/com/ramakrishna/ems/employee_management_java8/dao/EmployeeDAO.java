package com.ramakrishna.ems.employee_management_java8.dao;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.ramakrishna.ems.employee_management_java8.EmployeeApplication;
import com.ramakrishna.ems.employee_management_java8.model.Employee;

@Repository
public class EmployeeDAO {

	private final EmployeeApplication employeeApplication;

	@Autowired
	private JdbcTemplate jdbcTemplate;

	EmployeeDAO(EmployeeApplication employeeApplication) {
		this.employeeApplication = employeeApplication;
	}

	// CREATE
	public int save(Employee employee) {
		String sql = "INSERT INTO employees (name,department,salary) VALUES (?,?,?)";
		return jdbcTemplate.update(sql, employee.getName(), employee.getDepartment(), employee.getSalary());
	}

	// READ
	public List<Employee> findAll() {
		String sql = "SELECT * FROM employees";
		return jdbcTemplate.query(sql, (rs, rowNum) -> new Employee(rs.getInt("id"), rs.getString("name"),
				rs.getString("department"), rs.getDouble("salary")));
	}

	// FIND BY ID using Optional
	public Optional<Employee> findById(Integer id) {
		String sql = "SELECT * FROM employees WHERE id=?";

		List<Employee> employees = jdbcTemplate.query(sql, new Object[] { id },
				(rs, rowNum) -> new Employee(rs.getInt("id"), rs.getString("name"), rs.getString("department"),
						rs.getDouble("salary")));

		return employees.stream().findFirst();

	}

	// UPDATE
	public int update(Integer id, Double salary) {
		String sql = "UPDATE employees SET salary=? WHERE id=?";

		return jdbcTemplate.update(sql, salary, id);
	}

	// DELETE
	public int delete(Integer id) {
		String sql = "DELETE FROM employees WHERE id=?";
		return jdbcTemplate.update(sql, id);
	}
}
