package model;

import java.time.LocalDate;

public class Encyclopedia extends Material {
	private int volumeNumber;
	public Encyclopedia(String title, String author, LocalDate date, int volumeNumber) {
		super(title,author,date);
		this.volumeNumber = volumeNumber;
	}

	@Override
	public String toString() {
		return "Material: Encyclopedia, " + super.toString() + ", volume number: " + this.volumeNumber;
	}
}
