package DAOEX;

import java.util.List;

public interface DAOInterface {

    void addEmployee(Employee employee);
    void updateEmployee(Employee employee);
    void deleteEmployee(Employee employee);

    List<Employee> getAllEmployees();
    Employee getByEmpId(int emp_id);
}
