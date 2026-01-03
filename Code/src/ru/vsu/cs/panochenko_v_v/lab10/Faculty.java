package ru.vsu.cs.panochenko_v_v.lab10;

import java.util.*;

public class Faculty {

	private University university;
	private List<Institute> institutes;
	private Employee dean;
	private String name;

	public Faculty(University university, List<Institute> institutes, String name) {
		this.university = university;
		this.institutes = institutes;
		this.name = name;
	}
	public void setDean(Employee dean) {
		this.dean = dean;
	}

	public Employee getDean() {
		return dean;
	}

	public University getUniversity() {
		return university;
	}

	public void setUniversity(University university) {
		this.university = university;
	}

	public List<Institute> getInstitutes() {
		return institutes;
	}

	public void setInstitutes(List<Institute> institutes) {
		this.institutes = institutes;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}
}