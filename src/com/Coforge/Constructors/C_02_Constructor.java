package com.Coforge.Constructors;

public class C_02_Constructor {
	
	public C_02_Constructor(int a,int b){
		int c=a+b;
		System.out.println("Sum is: "+c);
	}
	public C_02_Constructor(double a,double b){
		double c=a+b;
		System.out.println("Sum is: "+c);
	}
	public void display() {
		System.out.println("Constructor overloading is done successfully!!");
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		C_02_Constructor obj1=new C_02_Constructor(10,20);
		obj1.display();
		obj1.display();
		C_02_Constructor obj2=new C_02_Constructor(20.55,30.55);
		obj2.display();
	}

}
