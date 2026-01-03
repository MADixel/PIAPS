package ru.vsu.cs.panochenko_v_v.lab10;

import java.util.*;

public class Course {

	private int courseID;
	private String name;
	private int hours;

	public Course(int courseID, String name, int hours) {
		this.courseID = courseID;
		this.name = name;
		this.hours = hours;
	}

	public int getCourseID() {
		return courseID;
	}

	public void setCourseID(int courseID) {
		this.courseID = courseID;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getHours() {
		return hours;
	}

	public void setHours(int hours) {
		this.hours = hours;
	}
}