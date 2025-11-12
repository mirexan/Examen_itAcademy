import application.LibraryManager;
import exception.MaterialDoesntExists;
import model.Book;
import model.Encyclopedia;
import model.Magazine;
import model.Material;

import java.time.LocalDate;
import java.util.List;

public class Main {
	public static void main(String[] args) {
		LibraryManager libraryManager = new LibraryManager();
		LocalDate now = LocalDate.now();
		List<Material> materialsToAdd = List.of(
				new Book("Mistborn I", "Brandom Sanderson", now.minusYears(15)),
				new Book("Mistborn II", "Brandom Sanderson", now.minusYears(13)),
				new Magazine("CosmereFreaks", "Brandom Sanderson", now.minusYears(1), 1),
				new Encyclopedia("CosmereRpg", "Brandom Sanderson", now.minusMonths(5), 1)
		);
		materialsToAdd.forEach(material -> System.out.println(" - " + libraryManager.addMaterial(material)));
		try {
			System.out.println("Searching by title 'Mistborn I' : \n"
					+ libraryManager.searchTitle("Mistborn I").toString());
		}
		catch(MaterialDoesntExists e){
			System.out.println(e.getMessage());
		}
		libraryManager.listMaterials();
		libraryManager.listMaterialsByYear(2011);

	}
}
