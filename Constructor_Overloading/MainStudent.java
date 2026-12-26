class MainStudent {
	public static void main (String args[]){
		
		Student obja1 = new Student();
		obja1.getStudent();
		
		Student obja2 = new Student(2000);
		obja2.getStudent();
		
		Student obja3 = new Student("ABC");
		obja3.getStudent();
		
		Student obja4 = new Student(3000, "CDE");
		obja4.getStudent();
		
		Student obja5 = new Student("FGH",4000);
		obja5.getStudent();
		
		

		
	}
} 