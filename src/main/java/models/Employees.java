package models;

import java.util.ArrayList;
import java.util.List;

public class Employees {

    private long counter = 0;
    private List<Employee> employeeList = new ArrayList<>();

    public void addEmployee(Employee employee) {
        employee.setEmployeeId(++counter);
        employeeList.add(employee);
    }

    public List<Employee> getEmployeeList() {
        return employeeList;
    }
}
