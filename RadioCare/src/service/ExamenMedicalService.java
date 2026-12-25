package service;

import java.util.List;
import dao.ExamenMedicalDao;
import entity.ExamenMedical;

public class ExamenMedicalService {

	private ExamenMedicalDao examenDao = new ExamenMedicalDao();

	
	
	public void ajouterExamenMedical(ExamenMedical examen) {
		if (examen.getIdExamen() == null || examen.getIdExamen().isEmpty()) {
			throw new IllegalArgumentException("le id examen est obligatoire");
		}
		if (examenDao.findById(examen.getIdExamen()) != null) {
			throw new IllegalArgumentException(" un examen avec une idExamen existe deja");
		}
		if (examen.getDureeEstimeeMinutes() <= 0 || examen.getTarifHT() <= 0) {
			throw new IllegalArgumentException(" la duree et le tarif doivent etre >0");
		}
		if (examen.getLibelle() == null || examen.getLibelle().isEmpty()) {
			throw new IllegalArgumentException("le libelle est obligatoire ");
		}
		if (examen.getCodeActe() == null || examen.getCodeActe().isEmpty()) {
			throw new IllegalArgumentException("le code acte est obligatoire ");
		}
		examenDao.save(examen);
	}

	
	
	
	
	public void modifierExamenMedical(ExamenMedical examen) {
		if (examenDao.findById(examen.getIdExamen()) == null) {
			throw new IllegalArgumentException(" ce examen n'existe pas");
		}
		if (examen.getDureeEstimeeMinutes() <= 0 || examen.getTarifHT() <= 0) {
			throw new IllegalArgumentException(" la duree et le tarif doivent etre >0");
		}
		if (examen.getLibelle() == null || examen.getLibelle().isEmpty()) {
			throw new IllegalArgumentException("le libelle est obligatoire ");
		}
		if (examen.getCodeActe() == null || examen.getCodeActe().isEmpty()) {
			throw new IllegalArgumentException("le code acte est obligatoire ");
		}
		examenDao.update(examen);
	}

	
	
	
	
	
	public void supprimerExamenMedical(String idExamen) {

		boolean supprime = examenDao.delete(idExamen);
		if (supprime== false) {
			throw new IllegalArgumentException(
					" imposiible de supprimer le examen  :" + idExamen + "n'existe pas");
		}
	}

	
	
	
	
	
	public ExamenMedical chercherParidExamen(String idExamen) {
		ExamenMedical e = examenDao.findById(idExamen);
		if (e == null) {
			throw new IllegalArgumentException(" aucun examen trouve avec le idExamen " + idExamen);
		}
		return e;
	}

	
	
	
	
	
	public List<ExamenMedical> listerTousLesExamenMedical() {
		return examenDao.findAll();
	}

}
