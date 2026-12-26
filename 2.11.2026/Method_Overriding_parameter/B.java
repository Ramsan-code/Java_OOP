 class B extends A{
	 int x = 100;
	 int y;
	 
	B(){
		this.y = 70 ;
		
	}
	
	void gety (){
		super(x);
		System.out.println("By "+ super.x);
		super.getx();	
		
	}
	
	void getx (){
		int x = 500;
		System.out.println("Local "+ x);
		System.out.println("Bx "+ this.x);
		System.out.println("Bx "+ super.x);
		
	}
}