package JDBCPackage;

import DAOEX.Employee;

import java.sql.*;
import java.util.Scanner;

public class CollableStatementDemo {
    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/JavaFS";
        String user = "root";
        String password = "Admin123";

        try(
                Scanner sc = new Scanner(System.in);
                Connection conn = DriverManager.getConnection(url, user, password);
                CallableStatement cs = conn.prepareCall("{call getEmployeeBYId(?)}");
        ) {

            System.out.println("Enter emp_id:");
            Integer empid = sc.nextInt();
            cs.setInt(1, empid);


            ResultSet rs = cs.executeQuery();
            while (rs.next()) {
                Integer emp_id = rs.getInt("emp_id");
                String emp_name = rs.getString("emp_name");
                String dept = rs.getString("dept");
                Double salary = rs.getDouble("salary");
                Integer experience = rs.getInt("experience");
                String city = rs.getString("city");
                Employee e = new Employee(emp_id, emp_name, dept, salary , experience, city);

                System.out.println(e.getEmp_id()+" "+e.getEmp_name()+" "+e.getDept()+" "+e.getSalary()+" "+e.getExperience()+ " "+e.getCity());
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
