package presentation;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import controlleur.PatientController;
import entity.Patient;

public class PatientMain {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		PatientController patientController = new PatientController();

		String choix ="";
		while (  !  (choix.equals("0")  )  )   {    // choix est string on ne peut pas utiliser != 
			System.out.println("1.ajouter\n2.chercher\n3.modifer\n4.supprimer\n5.lister\n0.quitter ");
			choix = sc.nextLine();
			
			
			if (choix.equals("1")) {
				System.out.print("CIN :");
				String cin = sc.nextLine();
				System.out.print("nom :");
				String nom = sc.nextLine();
				System.out.print("prenom :");
				String prenom = sc.nextLine();
				System.out.print("telephone :");
				String telephone = sc.nextLine();
				System.out.print("email :");
				String email = sc.nextLine();
				System.out.print("num assurance :");
				String NumAssurance = sc.nextLine();
				
				System.out.println("date de naissance (de la forme aaaa-mm-jj ):");
				try {
				LocalDate date = LocalDate.parse(sc.nextLine());
				Patient p= new Patient ( cin,  nom,  prenom,  date,  telephone,
						 email,  NumAssurance,  0,  new ArrayList<>());// lhistorique examen est vide pour un nv patient 
				patientController.ajouterPatient(p);
				System.out.println("patient ajoute");
				}catch (DateTimeParseException e) {
					System.out.println("date invalide ! exemple : 2006-06-20 ");
				}catch (IllegalArgumentException e ) {
					System.out.println(e.getMessage());
				}
			}
			else if (choix.equals("2")) {
					try {
						System.out.println("donner le cin :");
						String cin= sc.nextLine();
						Patient p = patientController.chercherPatient(cin);
						System.out.println("le patient est "+p);
					}catch(IllegalArgumentException e) {
						System.out.println(e.getMessage());
					}
					
					
			}else if (choix.equals("3")) {
					try {
						System.out.println("donner le cin :");
						String cin= sc.nextLine();
						Patient ancien = patientController.chercherPatient(cin);
						System.out.println("le patient est "+ancien);
						
						
						System.out.print("nom :");
						String nom = sc.nextLine();
						System.out.print("prenom :");
						String prenom = sc.nextLine();
						System.out.print("telephone :");
						String telephone = sc.nextLine();
						System.out.print("email :");
						String email = sc.nextLine();
						System.out.print("num assurance :");
						String NumAssurance = sc.nextLine();
						
						System.out.println("date de naissance (de la forme aaaa-mm-jj ):");
						LocalDate date = LocalDate.parse(sc.nextLine());
						
						Patient p= new Patient ( cin,  nom,  prenom,  date,  telephone,
								 email,  NumAssurance,ancien.getSoldeCompte(),ancien.getHistoriqueExamensIds() );
						patientController.modifierPatient(p);
						System.out.println("Patient modifie");
					
						}catch (DateTimeParseException e) {
							System.out.println("date invalide ! exemple : 2006-06-20 ");
						
						
						}catch (IllegalArgumentException e ) {
							System.out.println(e.getMessage());
						}
						
							
			}else if (choix.equals("4")) {
				try {
					System.out.println("donner le cin");
					String cin =  sc.nextLine();
					patientController.supprimerPatient(cin);
					System.out.println("patient supprimé");
				}catch(IllegalArgumentException e) {
					System.out.println(e.getMessage());
				}
				 
			}else if  (choix.equals("5")) {
				List<Patient> Liste= patientController.listerPatients();
					for (Patient p : Liste ) {
						System.out.println("la liste des patients est : " + p);
					}
			}else if (choix.equals("0")) {
				System.out.println("bye bye");
			}else {
				System.out.println("choix invalide");
			}
			
		}
	
	}

}
