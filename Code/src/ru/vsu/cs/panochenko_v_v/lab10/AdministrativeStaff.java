package ru.vsu.cs.panochenko_v_v.lab10;

public class AdministrativeStaff extends Employee {

	public AdministrativeStaff(Faculty faculty, int socialSecurityNumber, String name, String email) {
		super(faculty, socialSecurityNumber, name, email);
	}

	public void manageWork() {
		System.out.println("Административный работник " + getName() + " выполняет рабочие задачи");
	}



}