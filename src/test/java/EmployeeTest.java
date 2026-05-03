import models.Employee;
import models.Employees;
import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class EmployeeTest {

    public Employees employees;

    @Before
    public void setUp() {
        employees = new Employees();
    }

    @Test
    public void addAndGetEmployees() {
        System.out.println("Adding Employee1");
        employees.addEmployee(new Employee("Test1", "testLastName1", "22/08/1984"));
        System.out.println("Adding Employee2");
        employees.addEmployee(new Employee("Test2", "testLastName2", "22/09/1984"));
        System.out.println("Get Employees");
        employees.getEmployeeList().forEach(employee1 ->
                System.out.println(
                        "EmployeeId: " + employee1.getEmployeeId() +
                                ", LastName: " + employee1.getLastName() +
                                ", DOB: " + employee1.getDateOfBirth() +
                                ", Hash: " + employee1.hashCode() +
                                ", Object: " + employee1
                ));
        assertEquals(2, employees.getEmployeeList().size());
    }
}
