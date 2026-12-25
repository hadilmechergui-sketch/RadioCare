package dao;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import entity.ExamenMedical;

public class ExamenMedicalDao {
	
	
	private String fichier = "data/examens.json";
	
	private List<ExamenMedical> examens = new ArrayList<>();
	
	
	
	private Gson gson = new GsonBuilder()
			.setPrettyPrinting()
			.create();
	
	
	
	public ExamenMedicalDao() {  //  le constructeur charge le fichier
		charger();
	}
	
	
	
	private void sauvegarder() {    // enregistrer le fichier
		File f = new File(fichier);
		f.getParentFile().mkdirs();// si data nexiste pas le cree
		
		try (FileWriter writer = new FileWriter(f)){// ouvre le fichier pour ecrire
			gson.toJson(examens , writer);  // write in the file
		}catch (IOException e) {
			throw new RuntimeException("impossible d'ecrire dans le fichier examens.json",e);
		}
	}
	
	
	
	
	
	private void charger() {    // lire le fichier
		File f = new File(fichier);
		if (!f.exists()) {
			return ;
		}
		try (FileReader reader = new FileReader(f)){
			ExamenMedical [] tableau = gson.fromJson(reader, ExamenMedical[].class);   //traduite le json  en un tableau avec gson
			if (tableau != null) {
				examens =new ArrayList<>(Arrays.asList(tableau)); // tableau ll liste
				
			}
		}catch (IOException e) {
			throw new RuntimeException("impossible de lire le fichire examens.json",e);
		}
	}
	
	
	
	
	
	
	
	
	public List<ExamenMedical> findAll(){
		return examens;
	}
	
	
	public ExamenMedical findById(String id) {
		for(ExamenMedical e : examens) {
			if(e.getIdExamen().equals(id)) {
				return e;
			}
		}
		return null;
	}
	
	
	
	
	public void save(ExamenMedical e) {
		examens.add(e);
		sauvegarder(); // enregister dans le json
	}
	
	public void update(ExamenMedical e) {
		for (int i =0 ; i<examens.size(); i++) {
			if (examens.get(i).getIdExamen().equals(e.getIdExamen())) {
				examens.set(i,e);
				sauvegarder();
				return  ;
			}
		}
	}
	
	public boolean delete(String id ) {
		ExamenMedical p = findById(id);
		if (p== null) {
			return false;
		}
		examens.remove(p);
		sauvegarder();
		return true;
	}
	
	
	
	
	
	
	
	
	

	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}
