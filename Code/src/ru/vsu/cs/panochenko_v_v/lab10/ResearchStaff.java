package ru.vsu.cs.panochenko_v_v.lab10;

import java.util.*;

public class ResearchStaff extends Employee {

	private String researchArea;
	private List<Project> projects;
	private List<ProjectAssignment> assignments;


	public ResearchStaff(Faculty faculty, int socialSecurityNumber, String name, String email, String researchArea) {
		super(faculty, socialSecurityNumber, name, email);
		this.researchArea = researchArea;
		this.projects = new ArrayList<>();
		this.assignments = new ArrayList<>();
	}

	public String getResearchArea() {
		return researchArea;
	}

	public void setResearchArea(String researchArea) {
		this.researchArea = researchArea;
	}

	public List<Project> getProjects() {
		return projects;
	}

	public List<ProjectAssignment> getAssignments() {
		return assignments;
	}

	public void setProjects(List<Project> projects) {
		this.projects = projects;
	}

	public void addAssigment(ProjectAssignment assignment) {
		assignments.add(assignment);
	}

	public void  addProject(Project project) {
		projects.add(project);
	}

	public StringBuilder publishResearch() {
		if (projects != null && !projects.isEmpty()) {
			StringBuilder research = new StringBuilder(getName() + " опубликовал(а) исследования, проведённые в " + getResearchArea() + ": ");
			for (int i = 0; i < projects.size(); i++) {
				research.append(projects.get(i).getName());
				if (i < projects.size() - 1) {
					research.append(", ");
				}
			}
			return research;
		}
		return new StringBuilder("Нет текущих проектов");
	}

}