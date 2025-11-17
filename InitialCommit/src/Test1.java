
public class Test1 {
	
	public static void main(String[] args) {
		
		Student s = new Student();
		s.setName("Nikhil");
		s.setAddress("pune");
		s.setAge(25);
		
		System.out.println("Name: " + s.getName());
		System.out.println("Address: " + s.getAddress());
		System.out.println("Age: " + s.getAge());
	}

}


class Student{
	
	private String name;
	private String address;
	private int age;
	
	public void setName(String name) {
		this.name= name;
	}
	
	public String getName() {
		return name;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}

	
	
	
}