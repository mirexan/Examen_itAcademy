package model;

import java.time.LocalDate;

public class Magazine extends Material{
	private int releaseNumber;
	public Magazine(String title, String author, LocalDate date, int releaseNumber) {
		super(title,author,date);
		this.releaseNumber = releaseNumber;
	}
	@Override
	public String toString() {
		return "Material: Magazine, " + super.toString() + ", Release number: " + this.releaseNumber;
	}
}
