package com.ot.mt.saas.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

import org.springframework.stereotype.Service;

import com.ot.mt.saas.vo.Employee;

/**
 * In-memory implementation of {@link EmployeeService} used for demo/testing.
 * It initializes 20 static Employee entries and supports basic CRUD operations.
 */
@Service
public class EmployeeServiceImpl implements EmployeeService {

    private final Map<String, Employee> employees = new ConcurrentHashMap<>();

    public EmployeeServiceImpl() {
        // initialize 20 static employees
        for (int i = 1; i <= 20; i++) {
            String id = String.valueOf(i);
            Employee e = new Employee(id,
                    "Employee " + i,
                    "employee" + i + "@example.com",
                    "Dept" + ((i - 1) % 5 + 1),
                    20 + (i % 10));
            employees.put(id, e);
        }
    }

    @Override
    public List<Employee> getAll() {
        return new ArrayList<>(employees.values());
    }

    @Override
    public Employee getById(String id) {
        return employees.get(id);
    }

    @Override
    public Employee create(Employee employee) {
        if (employee == null) return null;
        String id = employee.getId();
        if (id == null || id.isBlank()) {
            id = UUID.randomUUID().toString();
            employee.setId(id);
        }
        employees.put(id, employee);
        return employee;
    }

    @Override
    public Employee update(String id, Employee employee) {
        if (id == null || employee == null) return null;
        if (!employees.containsKey(id)) return null;
        // preserve id
        employee.setId(id);
        employees.put(id, employee);
        return employee;
    }

    @Override
    public boolean delete(String id) {
        if (id == null) return false;
        return employees.remove(id) != null;
    }

}
