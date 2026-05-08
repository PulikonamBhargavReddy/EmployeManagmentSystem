package com.company;

public class Intern extends Employee implements Bonus {
	int duration;

	public Intern(int empId, String name, double salary, int duration) {
		super(empId, name, salary);
		this.duration = duration;
	}

	@Override
	public double calculateBonus() {
		// TODO Auto-generated method stub
		return getSalary()*0.05;
	}

	@Override
	void displayDetails() {
		// TODO Auto-generated method stub
		super.displayDetails();
		System.out.println("Intern Duration:"+duration);
	}
	

}
