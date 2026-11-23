package presentation;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import dao.PatientDao;
import entity.Patient;

public class PatientMain {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		PatientDao dao = new PatientDao();
		System.out.print("CIN :");
		String cin = sc.nextLine();
		System.out.print("nom :");
		String nom = sc.nextLine();
		System.out.print("prenom :");
		String prenom = sc.nextLine();
		System.out.println("date de naissance :");
		LocalDate date = LocalDate.parse(sc.nextLine().trim());
		System.out.print("telephone :");
		String telephone = sc.nextLine();
		System.out.print("email :");
		String email = sc.nextLine();
		System.out.print("num assurance :");
		String NumAssurance = sc.nextLine();
		
		System.out.print("solde compte :");
		double soldeCompte =Double.parseDouble(sc.nextLine());
		
		
		List<String> historiqueExamensIds = new ArrayList<>();
		
		Patient p= new Patient ( cin,  nom,  prenom,  date,  telephone,
				 email,  NumAssurance,  soldeCompte,  historiqueExamensIds);
		dao.save(p);
		
		System.out.println("patient enregistree");
		System.out.println(dao.findAll());
	}

}
