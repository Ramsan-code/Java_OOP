class Student {
	int id;
	String name;
	int m1;        //Intance variable
	int m2;
	int m3;
	
	void setStudent(int id,String name,int m1,int m2,int m3){  //parameter method
		this.id = id;
		this.name = name;
		this.m1 = m1;
		this.m2 = m2;
		this.m3 = m3;
	}
	
	int calTotal(){
		int total = 0;
		total= this.m1 + this.m2 + this.m3;
		return total;
	}
	
	double calcAvg(int total) {
		double avg = 0.0;
		avg = total / 3.0;
		return avg;           //return method
	}
	char getResult(double avg) {
		char grade;
		if (avg >= 75) {
			grade = 'A';
		} else if (avg >= 65) {
			grade = 'B';
		} else if (avg >= 55) {
			grade = 'C';
		} else if (avg >= 45) {
			grade = 'S';
		} else {
			grade = 'F';
		}
		return grade;
	}
	void display() {
		
		int total = this.calTotal();
		double avg = this.calcAvg(total);
		char grade = this.getResult(avg);
		
		System.out.println("ID:" + this.id);
		System.out.println("Name: " +this.name);
		System.out.println("Mark 1: " + this.m1);
		System.out.println("Mark 2: " + this.m2);
		System.out.println("Mark 3: " + this.m3);
		System.out.println("Total Marks:" + total);
		System.out.println("Total Avarge:" + avg);
		System.out.println("Result:" + grade );
		
	}
}