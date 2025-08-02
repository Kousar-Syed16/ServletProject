package com.codegnan.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.codegnan.dto.Employee;
import com.codegnan.factories.ConnectionFactory;

public class EmployeeDaoImpl implements EmployeeDao {

	@Override
	public String save(Employee employee) {
		String status = "failure";
		try {
			if(findById(employee.getEno())==null) {
				try(Connection con = ConnectionFactory.getConnection();
						PreparedStatement ps = con.prepareStatement("insert into emp1 values(?,?,?,?)")){
					ps.setInt(1, employee.getEno());
					ps.setString(2, employee.getEname());
					ps.setFloat(3, employee.getEsal());
					ps.setString(4, employee.getEaddr());
					if(ps.executeUpdate()==1) {
						status = "success";
					}
				}
			}else {
				status = "existed";
			}
		}catch(Exception e) {
			e.printStackTrace();
		}
		return status;
	}

	@Override
	public Employee findById(int eno) {
		Employee employee = null;
		try(Connection con = ConnectionFactory.getConnection();
				PreparedStatement ps = con.prepareStatement("select * from emp1 where eno=?")){
			ps.setInt(1, eno);
			try(ResultSet rs = ps.executeQuery()){
				if(rs.next()) {
					employee = new Employee();
					employee.setEno(rs.getInt("eno"));
					employee.setEname(rs.getString("ename"));
					employee.setEsal(rs.getFloat("esal"));
					employee.setEaddr(rs.getString("eaddr"));
				}
			}
		}catch(Exception e) {
			e.printStackTrace();
		}
		return employee;
	}

	@Override
	public List<Employee> findAll() {
		List<Employee> employees = new ArrayList<>();
		try(Connection con = ConnectionFactory.getConnection();
				PreparedStatement ps = con.prepareStatement("select * from emp1");
				ResultSet rs = ps.executeQuery()){
			while(rs.next()) {
				Employee emp = new Employee();
				emp.setEno(rs.getInt("eno"));
				emp.setEname(rs.getString("ename"));
				emp.setEsal(rs.getFloat("esal"));
				emp.setEaddr(rs.getString("eaddr"));
				employees.add(emp);
				
			}
			
		}catch(Exception e) {
			e.printStackTrace();
		}
		return employees;
	}

	@Override
	public String update(Employee employee) {
		String status = "failure";
		try(Connection con = ConnectionFactory.getConnection();
				PreparedStatement ps = con.prepareStatement("update emp1 set ename=?, esal=?,"+"eaddr=? where eno=?")){
			ps.setString(1, employee.getEname());
			ps.setFloat(2, employee.getEsal());
			ps.setString(3, employee.getEaddr());
			ps.setInt(4, employee.getEno());
			if(ps.executeUpdate() == 1) {
				status = "success";
			}
		}catch(Exception e) {
			e.printStackTrace();
		}
		return status;
	}

	@Override
	public String deleteById(int eno) {
		String status = "failure";
		try(Connection con = ConnectionFactory.getConnection();
				PreparedStatement ps = con.prepareStatement("delete from emp1 where eno=?")){
			ps.setInt(1, eno);
			if(ps.executeUpdate()==1) {
				status = "success";
			}
		}catch(Exception e) {
			e.printStackTrace();
		}
		return status;
	}
}
