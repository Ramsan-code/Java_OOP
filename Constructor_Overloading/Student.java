class Student {
	int id;
	String name;
	
	 Student(){
		this.id = 1000;
		this.name = "ramsan";
		
	}
	
	 Student(int id){
		this.id = id;
		this.name = "sabesan";
		
	}
	
	 Student(String name){
		this.id = 1500;
		this.name = name;
		
	}
		
	 Student(int id , String name){
		this.id = id;
		this.name = name;
		
	}
	
	 Student(String name , int id){
		this.id = id;
		this.name = name;
		
	}
	
	  getStudent(){
		System.out.println("id "+this.id);
		System.out.println("Name "+ this.name);
		
	}
}