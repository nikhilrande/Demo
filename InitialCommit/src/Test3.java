//To check this is overriding of overriding which method will be call

//overriding -> Parent
//overloading -> Child;

public class Test3 {

	public static void main(String[] args) {
//		OL				OR
		Parent1 p = new Child1();
//		System.out.println(p.m1());
				
		
	}
	
}

class Parent1{
	
	public String m1(Integer i) {
		return "Thid is Parent " + i;
		
	}
	
}

class Child1 extends Parent1{
	
	public String m1(String i) {
		return "Thid is Child " + i;
		
	}
	
	
}