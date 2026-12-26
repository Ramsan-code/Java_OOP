class Employee {
	int id;
	String name;
	double basicSalary;
	
	void setEmployee(){
		this.id = 13;
		this.name = "Ramsan";
		this.basicSalary = 100000;
	}
	double calBonus(){
		double bonus = 0.0;
		
		if(this.basicSalary > 100000){
			bonus = this.basicSalary * 0.10;
		}
		else {
			bonus = this.basicSalary * 0.05;
		}
		return bonus;
	}
	void DisplayEmployee(){	
		System.out.println("ID:"+id);
		System.out.println("Name:"+name);
		System.out.println("Basic Salary:"+basicSalary);
		double b = this.calBonus();
		
		System.out.println("Bouns:" + b);
		System.out.println("Netsalary:" + (b+this.basicSalary));
	}

}