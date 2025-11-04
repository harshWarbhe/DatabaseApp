package DAOEX;

public class Employee {
    private Integer emp_id;
    private String emp_name;
    private String dept;
    private Double salary;
    private Integer experience;
    private String city;

    public Employee() {
    }

    public Employee(Integer emp_id, String emp_name, String dept, Double salary, Integer experience, String city) {
        this.emp_id = emp_id;
        this.emp_name = emp_name;
        this.dept = dept;
        this.salary = salary;
        this.experience = experience;
        this.city = city;
    }

    public int getEmp_id() {
        return emp_id;
    }

    public void setEmp_id(int emp_id) {
        this.emp_id = emp_id;
    }

    public String getEmp_name() {
        return emp_name;
    }

    public void setEmp_name(String emp_name) {
        this.emp_name = emp_name;
    }

    public String getDept() {
        return dept;
    }

    public void setDept(String dept) {
        this.dept = dept;
    }

    public Double getSalary() {
        return salary;
    }

    public void setSalary(Double salary) {
        this.salary = salary;
    }

    public Integer getExperience() {
        return experience;
    }

    public void setExperience(Integer experience) {
        this.experience = experience;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }
}
