package com.codegnan.service;

import java.util.List;

import com.codegnan.dao.EmployeeDao;
import com.codegnan.dao.EmployeeDaoImpl;
import com.codegnan.dto.Employee;

public class EmployeeServiceImpl implements EmployeeService {

EmployeeDao dao = new EmployeeDaoImpl();
	@Override
	public String addEmployee(Employee employee) {
		return dao.save(employee);
	}

	@Override
	public Employee getEmployeeById(int eno) {
		return dao.findById(eno);
	}

	@Override
	public List<Employee> getAllEmployees() {
		return dao.findAll();
	}

	@Override
	public String updateEmployee(Employee employee) {
		return dao.update(employee);
	}

	@Override
	public String deleteEmployee(int eno) {
		return dao.deleteById(eno);
	}

}
