package DAOEX;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        DAOInterface dao = new EmployeeDAOImpl();
//
//      dao.addEmployee(new Employee(109,"peri","IT",12345.98,0,"Nagpur"));

        Employee e = dao.getByEmpId(109);
        System.out.println(e.getEmp_id()+" "+e.getEmp_name()+" "+e.getDept()+" "+e.getSalary());


    }
}
