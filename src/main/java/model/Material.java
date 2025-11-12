package model;

import java.time.LocalDate;
import java.util.Objects;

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

	@Override
	public boolean equals(Object o) {
		if (o == null || getClass() != o.getClass())
			return false;
		Material material = (Material) o;
		return Objects.equals(this.title, material.title) &&
				Objects.equals(this.author, material.author) &&
				Objects.equals(this.creationDate, material.creationDate);
	}

	@Override
	public int hashCode() {
		return Objects.hash(this.title, this.author, this.creationDate);
	}
}
