package model;

import java.time.LocalDate;

public abstract class Material {
	private String title;
	private String author;
	private LocalDate creationDate;
	public Material (String title, String author, LocalDate creationDate) {
		this.title = title;
		this.author = author;
		this.creationDate = creationDate;
	}
	public String getTitle() {
		return this.title;
	}
	public String getAuthor() {
		return this.author;
	}
	public LocalDate getCreationDate() {
		return this.creationDate;
	}
	@Override
	public String toString() {
		return "Title: " + this.title + ", Author: " + this.author + ", CreationDate: " + this.creationDate;
	}
}
