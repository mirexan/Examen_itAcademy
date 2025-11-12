package application;

import exception.MaterialDoesntExists;
import exception.MaterialDuplicateException;
import model.Material;
import java.util.HashSet;
import java.util.Set;

public class LibraryManager {
	private Set<Material> library;
	public LibraryManager(){
		this.library = new HashSet<>();
	}
	public Set<Material> getLibrary() {
		return this.library;
	}
	public String addMaterial(Material material) {
		if(isDuplicate(material)){
			throw new MaterialDuplicateException("Material already exists");
		}
		this.library.add(material);
		return material.toString() + " has been added to colection" ;
	}
	public String searchTitle(String title) {
		
	}

	public boolean isDuplicate(Material material) {
		for (Material mat : this.library) {
			if (mat.equals(material)) {
				return true;
			}
		}
		return false;
	}

	}
}
