import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Professor {

	// !!!! Des méthodes de vérification de la saisie de l'utilisateur sont à implémenter à l'avenir !!!!!!
	
	// Méthode pour récupérer l'identité de l'élève (prénom ou nom)
	public static String getStudentIdentity(Scanner scan, String prompt) {
		System.out.println(prompt);
		return scan.next();
	}
	
	// Méthode pour récupérer les notes d'un élève
	public static ArrayList<Integer> getStudentGrades(Scanner scan) {
		scan.nextLine();
		System.out.println("Saisissez les notes de l'élèves : ");
		return arrayStringToListInt(scan.nextLine().trim().split(" "));
	}
	
	// Méthode qui convertit un tableau de chaînes de caractères en liste d'entiers
	public static ArrayList<Integer> arrayStringToListInt(String [] arrayListString) {
		ArrayList<Integer> arrayListInt = new ArrayList<>();

		for (String grade : arrayListString) {
		    arrayListInt.add(Integer.parseInt(grade));
		}
		return arrayListInt;	
	}
	
	
	// Méthode pour trier les élèves par ordre croissant ou décroissant
	public static void sortStudentsByName(Map<String, ArrayList<Integer>> allStudents, String prompt){
		
		 // Convertir les clés en liste
	    ArrayList<String> studentNames = new ArrayList<>(allStudents.keySet());
	    
	    if (prompt.equals("croissant")) {
	    	Collections.sort(studentNames);
	    }
	    else {
	    	Collections.sort(studentNames);
	    	Collections.reverse(studentNames);
	    }
	    
	    System.out.println("Voici la liste de vos élèves par ordre " + prompt + " : ");
		
	    for (String student : studentNames) {
	    	System.out.println(student);
	    }  
	}
	

	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		
		// Dictionnaire pour stocker tous les élèves en utilisant le HashMap :
        // clé = nom + prénom de l'élève, valeur = liste de ses notes
		Map<String, ArrayList<Integer>> allStudents = new HashMap<>();
		
		System.out.println("Avez-vous un élève à enregistrer ? ");
		String registerOtherStudent = scan.nextLine().trim();
		
		// Boucle pour enregistrer plusieurs élèves
		while (registerOtherStudent.equals("oui")) {
			
			// On récupère l'identité de l'élève
			String firstname = getStudentIdentity(scan, "Prénom de l'élève : ");
			String lastname = getStudentIdentity(scan, "Nom de l'élève : ");
			String studentName = firstname + " " + lastname;

			
			// On vérifie s'il a déjà été enregistré
			// S'il n'est pas enregistré ->
			if (!allStudents.containsKey(studentName)) {
				// On récupère ses notes
				ArrayList<Integer> arrayGradesInt = getStudentGrades(scan);
				
				// On affiche les notes et la moyenne de l'élève
				System.out.println("Les notes de " + studentName + " sont : " + arrayGradesInt);
				System.out.println("La moyenne de " + firstname + " " + lastname + " est : " + ArrayUtils.getAverageGrade(arrayGradesInt));
				
				// On enregistre l'élève via le HashMap
				allStudents.put(studentName, arrayGradesInt);
			}
			
			// S'il est enregistré ->
			else {
				// On affiche directement ses notes et sa moyenne
				ArrayList<Integer> currentStudentGrades = allStudents.get(studentName);
				System.out.println("Elève déjà enregistré");
				System.out.println("Les notes de " + studentName + " sont : " + currentStudentGrades);
				System.out.println("La moyenne de " + studentName + " est : " + ArrayUtils.getAverageGrade(currentStudentGrades));
			}
			
			// On demande au professeur s'il veut ajouter un autre élève
			System.out.println("Avez-vous un élève à enregistrer ? ");
			registerOtherStudent = scan.next().trim();
		}

		// On trie et affiche le résultat
		sortStudentsByName(allStudents, "croissant");
		sortStudentsByName(allStudents, "décroissant");
		
		scan.close();
	}
	

}
