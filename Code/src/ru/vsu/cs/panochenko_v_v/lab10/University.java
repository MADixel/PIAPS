package ru.vsu.cs.panochenko_v_v.lab10;

import java.util.*;

public class University {

	private List<Faculty> faculties;
	private String name;

	public University(List<Faculty> faculties, String name) {
		this.faculties = faculties;
		this.name = name;
	}

	public void addFaculty (Faculty faculty) {
		faculties.add(faculty);
	}
}