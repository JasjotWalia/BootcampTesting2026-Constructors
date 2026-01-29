package com.Coforge.Constructors;

public class Website {
	String webName;
	int webAge;
	
	Website(String name,int age){
		this.webName=name;
		this.webAge=age;
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Website obj1=new Website("Larry Page and Sergey Brin",28);
		Website obj2=new Website("https://google.com",28);
		System.out.println(obj1.webName+" "+obj1.webAge);
		System.out.println(obj2.webName+" "+obj2.webAge);
	}

}
