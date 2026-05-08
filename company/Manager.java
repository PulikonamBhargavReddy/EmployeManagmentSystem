package com.company;

 class Manager extends Employee implements Bonus{
	 int teamSize;

	 public Manager(int empId, String name, double salary, int teamSize) {
		super(empId, name, salary);
		this.teamSize = teamSize;
	 }

	 @Override
	 public double calculateBonus() {
		// TODO Auto-generated method stub
		return getSalary()*0.20;
	 }

	 @Override
	 void displayDetails() {
		// TODO Auto-generated method stub
		super.displayDetails();
		System.out.println("Team Size:"+ teamSize);
	 }
	 
	

}
