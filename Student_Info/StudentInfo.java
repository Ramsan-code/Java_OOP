class StudentInfo {
	int id;
	String name;
	int mark[];
	
	StudentInfo(int id,String name){
		this.id = id;
		this.name = name;
	}
	
	void setMark(int[] mark){  
		this.mark = mark;
	}
	
	int calTotal(){
		int total = 0;
		
		//[40,60,80,40] length= 4
		//  0, 1, 2, 3
		for (int i = 0; i < this.mark.length; i++){
			total += this.mark[i];
		} 
		return total; //220 
	}
	
	double calcAvg(int total) {
		double avg = 0.0;
		avg = (double)total / this.mark.length; // 220/4= 55.0
		return avg;    //55.0       
	}
	

	char getResult(double avg) {
		char grade = '\u0000';
		if (avg >= 75) {
			grade = 'A';
		} else if (avg >= 65) {
			grade = 'B';
		} else if (avg >= 55) {
			grade = 'C'; // stop
		} else if (avg >= 45) {
			grade = 'S';
		} else {
			grade = 'F';
		}
		return grade; // 'C'
	}
	
	String[] subject(){
		String setResult [] = new String [mark.length];
		
		for(int i = 0 ; i < this.mark.length; i++){
			if(mark[i] >= 45){
				setResult[i] = "pass";
			}
				else{
					setResult[i] = "fail";
				}
				
			
		}
		
		return setResult;
	}
	
	void display() {
		System.out.println("ID:" + this.id);
		System.out.println("Name: " +this.name);	
			
		int tot = this.calTotal(); //220
		System.out.println("Total : " + tot);
		
		double av = this.calcAvg(tot); //55.0 
		System.out.println("Avarage :"+ av);
		
		char gra = this.getResult(av); // 'C'
		System.out.println("Grade "+ gra);
		
		String[]res = this.subject();
		
		for (int i = 0 ; i < this.mark.length ; i++){
			System.out.println("Subject "+ (i+1));
			System.out.println(" 	Marks: " + this.mark[i]);
			System.out.println( "Status: "+ res[i]);
		}
					
	}
}  