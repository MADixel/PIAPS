package ru.vsu.cs.panochenko_v_v.lab10;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class Project {

	private String name;
	private Date startDate;
	private Date endDate;
	private List<ProjectAssignment> assignments;

	public Project(String name, Date startDate, Date endDate) {
		this.name = name;
		this.startDate = startDate;
		this.endDate = endDate;
		this.assignments = new ArrayList<>();
	}

	public String getName() {
		return name;
	}

	public Date getStartDate() {
		return startDate;
	}

	public Date getEndDate() {
		return endDate;
	}

	public List<ProjectAssignment> getAssignments() {
		return assignments;
	}

	public void setName(String name) {
		this.name = name;
	}

	public void setStartDate(Date startDate) {
		this.startDate = startDate;
	}

	public void setEndDate(Date endDate) {
		this.endDate = endDate;
	}

	public void setAssignments(List<ProjectAssignment> assignments) {
		this.assignments = assignments;
	}

	public int calcDuration() {
		if (startDate != null && endDate != null) {
			int duration = (int) ((endDate.getTime() - startDate.getTime()) / (1000 * 60 * 60 * 24));
			if (assignments != null && !assignments.isEmpty()) {
				int totalDuration = 0;
				for (ProjectAssignment ass : assignments) {
					totalDuration += ass.getHours();
				}
				return (int) Math.max(1, duration / (totalDuration / 8.0));
			}
			return duration;
		}
		return 0;
	}

}