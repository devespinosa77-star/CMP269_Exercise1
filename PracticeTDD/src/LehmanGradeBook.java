public class LehmanGradeBook { 	
	
	// Calculates if a student passes based on a numeric grade
	public boolean isPassing(int grade) {
		validateGrade(grade);
		return grade >= 70;
	}
	
	public char getLetterGrade(int score) {
		validateGrade(score);
		
		if (score >= 90) {
			return 'A';
		} else if (score >=80) {
			return 'B';
		} else if (score >= 70) {
			return 'C';
		} else if (score >= 60) {
			return 'D';
		} else {
			return 'F';
		}
	}
	
	private void validateGrade(int grade) {
		if (grade < 0 || grade > 100) {
			throw new IllegalArgumentException("Grade must be between 0 and 100.");
		}
	}
}
