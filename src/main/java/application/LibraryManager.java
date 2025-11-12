package application;

import exception.MaterialDoesntExists;
import exception.MaterialDuplicateException;
import model.Material;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

public class LibraryManager {
	private Set<Material> library;
	public LibraryManager(){
		this.library = new HashSet<Material>();
	}
	public Set<Material> getLibrary() {
		return this.library;
	}
	public String addMaterial(Material material) {
		if(this.library.contains(material)){
			throw new MaterialDuplicateException("Material already exists");
		}
		this.library.add(material);
		return material.toString() + " has been added to collection";
	}
	public Material searchTitle(String title) {
		return this.library.stream()
				.filter(material -> (material.getTitle().equalsIgnoreCase(title)))
				.findFirst()
				.orElseThrow(() -> new MaterialDoesntExists("Material does not exist"));
	}

	public void listMaterials(){
		System.out.println("Listing materials : ");
		this.library.forEach(material -> System.out.println(" · " + material.toString()));
	}
	public void listMaterialsByYear(int year){
		System.out.println("Listing materials by year " + year + ": ");
		this.library.stream()
				.filter(material -> (material.getCreationDate().getYear() > year))
				.forEach(material -> System.out.println(" · " + material.toString()));
	}

}
