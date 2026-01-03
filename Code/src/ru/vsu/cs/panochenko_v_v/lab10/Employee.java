package ru.vsu.cs.panochenko_v_v.lab10;

public class Employee {

	private Faculty faculty;
	private int socialSecurityNumber;
	private String name;
	private String email;
	private static int counter;

	public Employee(Faculty faculty, int socialSecurityNumber, String name, String email) {
		this.faculty = faculty;
		this.socialSecurityNumber = socialSecurityNumber;
		this.name = name;
		this.email = email;
		increaseCounter();
	}

	public void increaseCounter() {
		counter++;
	}

	public Faculty getFaculty() {
		return faculty;
	}

	public int getSocialSecurityNumber() {
		return socialSecurityNumber;
	}

	public String getName() {
		return name;
	}

	public String getEmail() {
		return email;
	}

	public static int getCounter() {
		return counter;
	}

	public void setFaculty(Faculty faculty) {
		this.faculty = faculty;
	}

	public void setSocialSecurityNumber(int socialSecurityNumber) {
		this.socialSecurityNumber = socialSecurityNumber;
	}

	public void setName(String name) {
		this.name = name;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public void setCounter(int counter) {
		this.counter = counter;
	}
}