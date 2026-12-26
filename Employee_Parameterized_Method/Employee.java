class Employee {
	int id;
	String name;
	double basicSalary; //instant variable//
	double bonus;
	 
	
	
	void setEmployee(int id, String name, double basicSalary){ //parameter variable//
//parameter methode//
		this.id = id;
		this.name = name;
		this.basicSalary = basicSalary;
	}
	
	void calBonus(){ //default methode//
		if(basicSalary > 100000){
			bonus = basicSalary * 0.10;
		}
		else {
			bonus = basicSalary * 0.05;
		}
	}
	
	void DisplayEmployee(){
		System.out.println("ID:"+this.id);
		System.out.println("Name:"+this.name);
		System.out.println("Basic Salary:"+this.basicSalary);
		System.out.println("Bouns:" + this.bonus);
		System.out.println("Netsalary:" + (this.basicSalary+this.bonus));
	}

} 