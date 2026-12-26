class A {
	int id;
	String name;
	
	void setStudent(){
		this.id = 1000;
		this.name = "ramsan";
		
	}
	
	void setStudent(int id){
		this.id = id;
		this.name = "sabesan";
		
	}
	
	void setStudent(String name){
		this.id = 1500;
		this.name = name;
		
	}
		
	void setStudent(int id , String name){
		this.id = id;
		this.name = name;
		
	}
	
	void setStudent(String name , int id){
		this.id = id;
		this.name = name;
		
	}
	
	void getStudent(){
		System.out.println("id "+this.id);
		System.out.println("Name "+ this.name);
		
		
	}
}