package main.java1.com.TE;
import java.util.*;

public class EmployeeSalaryList {

	public static void main(String[] args) {

		List<Employee> list = Arrays.asList(
		new Employee("Balaji",840000000),
		new Employee("Akka", 870000000),
		new Employee("Appa", 1000000000),
		new Employee("Amma", 1000000000),
		new Employee("Amma", 1000000000));

		Employee emp = list.stream().sorted(Comparator.comparingDouble(Employee::getEmpSalary).reversed())
		.findFirst().get();

		System.out.println(emp.getEmpName());
		System.out.println(emp.getEmpSalary());



		String s1 ="JavaCharter";
		String s2 = new String(("JavaCharter"));
		String s3 ="JavaCharter";
		System.out.println(s1.equals(s3));
		System.out.println(s1.equals(s2));

		try {
			System.out.println("Inside try block");
			System.exit(0);
		}
		catch(Exception e)
		{
			System.out.println("Exception caught:"+e);
		}
		finally
		{
			System.out.println("In finally block");
		}
	}
}