package com.company;

 class Developer extends Employee implements Bonus{
	 String programmingLanguage;

	 public Developer(int empId, String name, double salary, String programmingLanguage) {
		super(empId, name, salary);
		this.programmingLanguage = programmingLanguage;
	 }

	 @Override
	 public double calculateBonus() {
		
		// TODO Auto-generated method stub
		return getSalary()*0.10;
		
		
	 }

	 @Override
	 void displayDetails() {
		// TODO Auto-generated method stub
		super.displayDetails();
		System.out.println("Programming Language: " + programmingLanguage);
	 }
	 
	 

}
