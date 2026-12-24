import java.util.Locale;
import java.util.Scanner;

import entities.Notes;

public class Program {
	
	public static void main(String [] args ) {
		
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		
		Notes nts = new Notes();
		
		System.out.println("Enter the grades: ");
		nts.nt1 = sc.nextDouble();
		nts.nt2 = sc.nextDouble();
		nts.nt3 = sc.nextDouble();		
		
		nts.finalGrade();
		System.out.println(nts);
		
	}
}
