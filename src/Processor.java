import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.Scanner;

public class Processor {

	public static void main(String[] args) {
		
		File outputFile = new File("grades_report.txt");
		System.out.println("Creating file at: " + outputFile.getAbsolutePath());
		
		
		// try-with-resources ensures both fileScanner and writer are closed
		try (Scanner fileScanner = new Scanner(new File("students.txt"));
			 PrintWriter writer = new PrintWriter("grades_report.txt")) {
			
			// Write a header immediately to guarantee the file is created
			writer.println("Grades Report");
			writer.println("=======");
			
			while (fileScanner.hasNextLine()) {
				
				String line = fileScanner.nextLine();
				Scanner lineScanner = new Scanner(line);
				
				try {
					String name = lineScanner.next();
					int score1 = Integer.parseInt(lineScanner.next());
					int score2 = Integer.parseInt(lineScanner.next());
					int score3 = Integer.parseInt(lineScanner.next());
					
					double average = (score1 + score2 + score3) / 3.0;
					
					// Throw custom exception if average < 60
					if (average < 60) {
						throw new LowGradeException("Average below 60");
					}
					
					writer.println("Student: " + name + " | Average " + average);
					
				} catch (NumberFormatException e) {
					System.out.println("Warning: Invalid data found. Skipping line -> " + line);
					
				} catch (LowGradeException e) {
					// Write warning report
					String name = line.split(" ")[0];
					writer.println("Student: " + line.split("")[0] + " | Average: Below Passing | Warning: Low Grade");
					
				} finally {
					lineScanner.close();
				}
			}
			
		} catch (FileNotFoundException e) {
			System.out.println("Error: students.txt file not found.");
			
		} 
		
		// Final Summary
		System.out.println("Processing Complete");
	}
}
