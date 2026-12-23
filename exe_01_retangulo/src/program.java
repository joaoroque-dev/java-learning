import java.util.Locale;
import java.util.Scanner;

import entities.Triangule;

public class program {
	
	public static void main(String [] args) {
		
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		
		Triangule triangule = new Triangule();
		
		System.out.println("Enter rectangle width and height: ");
		triangule.width = sc.nextDouble();
		triangule.height = sc.nextDouble();

		System.out.println(triangule);
			
		sc.close();
		
	}

}
