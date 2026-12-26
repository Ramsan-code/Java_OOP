class MainA {
	public static void main (String args[]){
		
		A obja1 = new A();
		
		obja1.setStudent();
		obja1.getStudent();
		
		A obja2 = new A();
		
		obja2.setStudent(2000);
		obja2.getStudent();
		
		A obja3 = new A();
		
		obja3.setStudent("ABC");
		obja3.getStudent();
		
		A obja4 = new A();
		
		obja4.setStudent(3000, "CDE");
		obja4.getStudent();
		
		A obja5 = new A();
		
		obja5.setStudent("FGH",4000);
		obja5.getStudent();
		
		

		
	}
} 