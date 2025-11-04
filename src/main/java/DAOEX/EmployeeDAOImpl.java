package DAOEX;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.List;

public class EmployeeDAOImpl implements DAOInterface {

    private static final String URL = "jdbc:mysql://localhost:3306/JavaFS";
    private static final String USERNAME = "root";
    private static final String PASSWORD = "Admin123";

    @Override
    public void addEmployee(Employee employee) {
        String query = "INSERT INTO Employee VALUES (?, ?, ?, ?, ?,?)";

        try(Connection connection = DriverManager.getConnection(URL, USERNAME, PASSWORD);
            PreparedStatement ps = connection.prepareStatement(query);) {

            ps.setInt(1, employee.getEmp_id());
            ps.setString(2, employee.getEmp_name());
            ps.setString(3, employee.getDept());
            ps.setDouble(4, employee.getSalary());
            ps.setInt(5, employee.getExperience());
            ps.setString(6, employee.getCity());

            int k = ps.executeUpdate();
            if (k > 0) {
                System.out.println("Employee has been added successfully");
            }
            else  {
                System.out.println("Employee has been added failed");
            }
        }catch(Exception e){
            e.printStackTrace();
        }
    }

    @Override
    public void updateEmployee(Employee employee) {

    }

    @Override
    public void deleteEmployee(Employee employee) {

    }

    @Override
    public List<Employee> getAllEmployees() {



        return List.of();
    }

    @Override
    public Employee getByEmpId(int emp_id) {
        String query = "SELECT * FROM Employee WHERE emp_id = ?";
        Employee employee = null;
        try(
                Connection connection = DriverManager.getConnection(URL, USERNAME, PASSWORD);
                PreparedStatement ps = connection.prepareStatement(query);
                ) {

            ps.setInt(1, emp_id);

            ResultSet rs = ps.executeQuery();

            if(rs.next()) {
                employee = new Employee(
                        rs.getInt("emp_id"),
                        rs.getString("emp_name"),
                        rs.getString("dept"),
                        rs.getDouble("salary"),
                        rs.getInt("experience"),
                        rs.getString("city")
                );
            }
        }
        catch (Exception e) {
            e.printStackTrace();
        }

        return employee;
    }
}
