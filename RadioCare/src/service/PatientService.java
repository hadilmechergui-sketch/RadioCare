package service;

import java.util.List;

import dao.PatientDao;

import entity.Patient;

public class PatientService {
	
	
	
	private PatientDao patientDao;
	
	
	
	
	public PatientService() {
		this.patientDao = new PatientDao();
	}
	
	
	
	
	
	public void ajouterPatient(Patient patient) {
		//condition nom
		String nom = patient.getNom();
		if (nom.length()==0) {
			throw new IllegalArgumentException("le nom est obligatoire");
		}
		for (int i =0 ; i<nom.length() ; i++) {
			if (!(Character.isLetter(  nom.charAt(i)  )  )  ) {// chaAt retourne le caract a la position i // et Character est une classe qui contient des outils pour les caracteres
				throw new IllegalArgumentException("le nom doit contenir que des lettres");
			}
		}
		// cond prenom
		String prenom = patient.getPrenom();
		if (prenom.length()==0) {
			throw new IllegalArgumentException("le prenom est obligatoire");
		}
		for (int i =0 ; i<prenom.length() ; i++) {
			if (!(Character.isLetter(prenom.charAt(i)  )  )  ) {
				throw new IllegalArgumentException("le prenom doit contenir que des lettres");
			}
		}
		//cond cin
		if (patient.getCinMatricule() == null || patient.getCinMatricule().isEmpty()) {
			throw new IllegalArgumentException("le cin est obligatoire");
		}
		
		if (patientDao.findById(patient.getCinMatricule())!= null ) {
			throw new IllegalArgumentException(" un patient avec une cin existe deja");
		}
		if (patient.getCinMatricule().length() != 8) {
			throw new IllegalArgumentException("le cin doit avoir 8 chiffre");
		}
		
		for (int i =0 ; i<patient.getCinMatricule().length() ; i++) {
			if (!(Character.isDigit(patient.getCinMatricule().charAt(i)  )  )  ) {
				throw new IllegalArgumentException("le cin ne doit contenir que des chiffre");
			}
		}
		// cond telephone 
		String tel = patient.getTelephone();
		if (tel.length() != 8) {
			throw new IllegalArgumentException("le telephone doit avoir 8 chiffre");
		}
		for (int i =0 ; i<tel.length() ; i++) {
			if (!(Character.isDigit(tel.charAt(i)  )  )  ) {
				throw new IllegalArgumentException("le telephone ne doit contenir que des chiffre");
			}
		}
		
		//  email
		
		String email=patient.getEmail();
		if (!email.contains("@")|| !email.contains(".")) {
			throw new IllegalArgumentException("email invalide");
		}
		
		// num assurance
		if (patient.getNumAssurance().length()==0) {
			throw new IllegalArgumentException("le num assurance est obligatoire ");
		}
		
		
		patientDao.save(patient);
	}
	
	
	
	
	
	
	
	
	
	public void modifierPatient(Patient patient) {
		if (patientDao.findById(patient.getCinMatricule())==null) {
			throw new IllegalArgumentException(" ce patient n'existe pas");
		}
		patientDao.update(patient);
	}
	
	
	
	
	
	
	
	public void supprimerPatient(String cin) {
		
		boolean supprime = patientDao.delete(cin);
		if (supprime==false) {
			throw new IllegalArgumentException("imposiible de supprimer le patient  :"+cin + "n'existe pas");
		}
	}
	
	
	
	
	
	
	
	public Patient chercherParCin(String cin) {
		Patient p = patientDao.findById(cin);
		if ( p== null) {
			throw new IllegalArgumentException(" aucun patient trouve avec le cin "+ cin);
		}
		return p;
	}
	
	
	
	
	
	
	
	
	public List<Patient> listerTousLesPatients(){
		return patientDao.findAll();
	}
	
	
	
	
}
