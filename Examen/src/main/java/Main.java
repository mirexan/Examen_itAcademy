import application.LibraryManager;
import model.Book;
import model.Library;
import model.Magazine;

import java.time.LocalDate;

public class Main {
	public static void main(String[] args) {
		LibraryManager libraryManager = new LibraryManager();
		Library sandersonLibrary = new Library();
		LocalDate now = LocalDate.now();
		libraryManager.addMaterial(new Book("Mistborn I", "Brandom Sanderson", now.minusYears(15)));
		libraryManager.addMaterial(new Magazine("CosmereFreaks", "Brandom Sanderson", now.minusYears(1),1));


	}
}
