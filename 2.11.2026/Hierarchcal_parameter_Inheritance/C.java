class C extends A {
	int z;
	C (int x,int z){
		
		super(x);		
		this.z = z;
		
	}
	void getz() {
		System.out.println("c " + this.z);
	}
}