
class Test {
	public static void main(String[] args) {

		Child p = new Child("Nikhil");
		p.m1();

	}

}

interface Parents{
	
	void m1();
	
}

class Child implements Parents{

	public Child(String name) {

		System.out.println("Name is : " + name);

	}

	@Override
	public void m1() {
	
		System.out.println("interface method");
		
	}

}