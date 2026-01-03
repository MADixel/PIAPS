package ru.vsu.cs.panochenko_v_v.lab10;

import java.util.*;

public class Lecturer extends ResearchStaff {

	private List<Course> taughtCourses;

	public Lecturer(Faculty faculty, int socialSecurityNumber, String name, String email, String researchArea, List<Course> taughtCourses) {
		super(faculty, socialSecurityNumber, name, email, researchArea);
		this.taughtCourses = taughtCourses;
	}

	public void teachCourse() {
		System.out.println("Лектор " + this.getName() + " ведёт курсы");
	}

	public void addCourse(Course course) {
		this.taughtCourses.add(course);
	}

}