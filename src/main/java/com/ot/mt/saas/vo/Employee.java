package com.ot.mt.saas.vo;

import java.util.Objects;

/**
 * Simple Employee value object used by the demo service.
 */
public class Employee {

	private String id;
	private String name;
	private String email;
	private String department;
	private Integer age;

	public Employee() {
	}

	public Employee(String id, String name, String email, String department, Integer age) {
		this.id = id;
		this.name = name;
		this.email = email;
		this.department = department;
		this.age = age;
	}

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getDepartment() {
		return department;
	}

	public void setDepartment(String department) {
		this.department = department;
	}

	public Integer getAge() {
		return age;
	}

	public void setAge(Integer age) {
		this.age = age;
	}

	@Override
	public boolean equals(Object o) {
		if (this == o) return true;
		if (o == null || getClass() != o.getClass()) return false;
		Employee employee = (Employee) o;
		return Objects.equals(id, employee.id);
	}

	@Override
	public int hashCode() {
		return Objects.hash(id);
	}

	@Override
	public String toString() {
		return "Employee{" +
				"id='" + id + "'" +
				", name='" + name + "'" +
				", email='" + email + "'" +
				", department='" + department + "'" +
				", age=" + age +
				'}';
	}

}
