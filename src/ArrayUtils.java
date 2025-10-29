import java.util.Arrays;

public class ArrayUtils {

	
	/**
     * Static method that returns the minimum grade from an array of integers.
     * @param arrayNumbers the array containing grades
     * @return the smallest grade found in the array
     */
	public static int getMinGrade(int [] arrayNumbers) {
		// Use a stream (IntStream) to process the array
		int minGrade = Arrays.stream(arrayNumbers) 
                .min()           
                .getAsInt();     

		System.out.println("Note minimale : " + minGrade);
		return minGrade;
		

	}
	
	/**
     * Static method that returns the maximum grade from an array of integers.
     * @param arrayNumbers the array containing grades
     * @return the highest grade found in the array
     */
	public static int getMaxGrade(int [] arrayNumbers) {
		// Use a stream (IntStream) to process the array
		int maxGrade = Arrays.stream(arrayNumbers) 
                .max()           
                .getAsInt();     

		System.out.println("Note maximale : " + maxGrade);
		return maxGrade;
	}
	
	/**
     * Static method that returns the average grade from an array of integers.
     * @param arrayNumbers the array containing grades
     * @return the average grade (as a double)
     */
	public static double getAverageGrade(int [] arrayNumbers) {
		// Use a stream (IntStream) to process the array
		double averageGrade = Arrays.stream(arrayNumbers)
                .average()
                .orElse(0.0);
		
		System.out.println("Moyenne : " + averageGrade);
		return averageGrade;
	}
	
	public static void main(String[] args) {
		// Initialize an array of grades
		int [] arrayGrades = {12, 0, 3, 13, 5, 9, 16, 14};
		
		getMaxGrade(arrayGrades);
		getMinGrade(arrayGrades);
		getAverageGrade(arrayGrades);
	}
}
