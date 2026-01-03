package ru.vsu.cs.panochenko_v_v.lab10;

import java.util.*;

public class Institute {

	private Faculty faculty;
	private String name;
	private String address;
	private List<ResearchStaff> researchStaff;

	public Institute(Faculty faculty, String name, String address, List<ResearchStaff> researchStaff) {
		this.faculty = faculty;
		this.name = name;
		this.address = address;
		this.researchStaff = researchStaff;
	}

	public Faculty getFaculty() {
		return faculty;
	}

	public void setFaculty(Faculty faculty) {
		this.faculty = faculty;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public List<ResearchStaff> getResearchStaff() {
		return researchStaff;
	}

	public void setResearchStaff(List<ResearchStaff> researchStaff) {
		this.researchStaff = researchStaff;
	}

	public void addResearchStaff(ResearchStaff staff) {
		this.researchStaff.add(staff);
	}

}