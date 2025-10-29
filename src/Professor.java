import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;

public class Professor {

	
	public static String getStudentIdentity(Scanner scan, String prompt) {
		System.out.println(prompt);
		return scan.next();
	}
	
	public static String getStudentGrades(Scanner scan) {
		scan.nextLine();
		System.out.println("Saisissez les notes de l'élèves : ");
		return scan.nextLine().trim();
	}
	
	
	public static int [] arrayStringToInt(String [] arrayString) {
		int [] arrayInt = new int[arrayString.length];
		
		for (int i = 0; i < arrayString.length; i++) {
			arrayInt[i] = Integer.parseInt(arrayString[i]);
		}
			
		return arrayInt;
	}
	
	
	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		
		System.out.println("Avez-vous un élève à enregistrer ? ");
		String otherStudent = scan.nextLine().trim();
		ArrayList<ArrayList<String>> allStudents = new ArrayList<>();
		
		while (otherStudent.equals("oui")) {
			// je récupère l'identité de l'élève
			String firstname = getStudentIdentity(scan, "Prénom de l'élève : ");
			String lastname = getStudentIdentity(scan, "Nom de l'élève : ");
			
			
			// je récupère les notes de l'élève
			String [] arrayGradesString = getStudentGrades(scan).split(" ");
			
			// j'affiche la moyenne de l'élève et son identité
			int [] arrayGradesInt = arrayStringToInt(arrayGradesString);
			double average = ArrayUtils.getAverageGrade(arrayGradesInt);
			System.out.println("La moyenne de " + firstname + " " + lastname + " est : " + average);
			
			// j'enregistre les infos de l'élève (nom prenom, notes)
			ArrayList<String> student = new ArrayList<>();
			student.add(firstname + " " + lastname);
			for (String grade : arrayGradesString) {
				student.add(grade);
			}
			
			// j'ajoute l'élève dans la classe
			allStudents.add(student);
	
			//System.out.println(allStudents);
			System.out.println("Avez-vous un élève à enregistrer ? ");
			otherStudent = scan.next();
		}
		scan.close();
	}
	

}
