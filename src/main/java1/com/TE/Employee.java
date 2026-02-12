package main.java1.com.TE;

public class Employee {

    private String empName;
    private int empSalary;

    public Employee(String empName, int empSalary) {
        this.empName = empName;
        this.empSalary = empSalary;
    }

    public void setEmpName(String empName) {
        this.empName = empName;
    }

    public String getEmpName() {
        return empName;
    }

    public void getEmpName(String empName) {
    }

    public void setEmpSalary(int empSalary) {
        this.empSalary = empSalary;
    }

    public int getEmpSalary() {
        return empSalary;
    }

    public String toString() {
        return "Employee Emp Name is {'" + empName + "'} and Emp Salary is {'" + empSalary + "'}";
    }
}