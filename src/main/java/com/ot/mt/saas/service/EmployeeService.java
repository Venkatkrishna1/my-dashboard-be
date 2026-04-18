/**
 * @author venkat.indhoju
 */
package com.ot.mt.saas.service;

import java.util.List;

import com.ot.mt.saas.vo.Employee;

/**
 * This is the service interface for Employee related operations. It defines the contract for fetching employee data.
 * 
 * @author venkat.indhoju
 */
public interface EmployeeService {
	
	/**
	 * Fetches a list of all employees.
	 * 
	 * @return a List of Employee objects representing all employees in the system.
	 */
	public List<Employee> getAll();
	
	/**
	 * Fetches an employee by their unique identifier.
	 * 
	 * @param id the unique identifier of the employee to fetch.
	 * @return an Employee object representing the employee with the specified ID, or null if no such employee exists.
	 */
	public Employee getById(String id);
	
	/**
	 * Creates a new employee record in the system.
	 * 
	 * @param employee the Employee object containing the details of the employee to be created.
	 * @return the Employee object representing the newly created employee, including any generated fields such as ID.
	 */
	public Employee create(Employee employee);
	
	/**
	 * Updates an existing employee record in the system.
	 * 
	 * @param id the unique identifier of the employee to update.
	 * @param employee the Employee object containing the updated details of the employee.
	 * @return the Employee object representing the updated employee, or null if no such employee exists.
	 */
	public Employee update(String id, Employee employee);
	
	/**
	 * Deletes an employee record from the system.
	 * 
	 * @param id the unique identifier of the employee to delete.
	 * @return true if the employee was successfully deleted, or false if no such employee exists.
	 */
	public boolean delete(String id);
	
	

}
