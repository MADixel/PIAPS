package ru.vsu.cs.panochenko_v_v.lab10;

public class ProjectAssignment {

	private int hours;
	private ResearchStaff researchStaff;
	private Project project;

	public ProjectAssignment(int hours, ResearchStaff researchStaff, Project project) {
		this.hours = hours;
		this.researchStaff = researchStaff;
		this.project = project;
	}

	public int getHours() {
		return hours;
	}

	public void setHours(int hours) {
		this.hours = hours;
	}

	public ResearchStaff getResearchStaff() {
		return researchStaff;
	}

	public void setResearchStaff(ResearchStaff researchStaff) {
		this.researchStaff = researchStaff;
	}

	public Project getProject() {
		return project;
	}

	public void setProject(Project project) {
		this.project = project;
	}
}