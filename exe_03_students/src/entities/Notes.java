package entities;

public class Notes {
	
	public String name;
	public double nt1;
	public double nt2;
	public double nt3;

	public double finalGrade() {
		
		return nt1 + nt2 +nt3;
		
	}
	
	public double missingPoints() {
		if (finalGrade() < 60) {
			
			return 60 - finalGrade();
		}else {
			
			return finalGrade();
		}
		
	}
	
	@Override
	
	public String toString() {
		
		if (finalGrade() < 60) {
			
			return String.format("FINAL GRADE = %.2f%nFALEID%nMISSING "
					+ "%.2f POINTS", finalGrade(), missingPoints());
		}else {
			
			return String.format("FINAL GRADE = %.2f%nPASS", finalGrade());
		}
	}
}	