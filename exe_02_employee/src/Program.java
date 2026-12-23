import java.util.Locale;
import java.util.Scanner;

import entites.Employee;

public class Program {
	
	public static void main(String [] args){
		
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		
		Employee emp = new Employee();
		
		System.out.print("Name: ");
		emp.name = sc.nextLine();
		System.out.print("Groos Salary: ");
		emp.grossSalary = sc.nextDouble();
		System.out.print("Tax: ");
		emp.tax = sc.nextDouble();
		
		System.out.println();
		
		System.out.printf("Name: %s%nGross "
				+ "Salary: %.2f%nTax: %.2f%n", emp.name, emp.grossSalary, emp.tax);
		
		System.out.printf("%n");
		System.out.printf("Employee: %s, $ %.2f%n", emp.name, emp.netSalary());
		
		System.out.printf("%n");
		System.out.print("Which percentage to increase salary? ");
		double percentage = sc.nextDouble();
		emp.increaseSalary(percentage);
		
		System.out.println();
		System.out.printf("Updated data: " + emp.name + " $ %.2f%n", emp.netSalary());
		
		sc.close();
	}
}
