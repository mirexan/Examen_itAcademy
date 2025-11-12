package model;

import java.time.LocalDate;

public class Book extends Material {
public Book(String title, String author, LocalDate date) {
	super(title,author,date);
}
	@Override
	public String toString() {
		return "Material: Book, " + super.toString();
	}
}
