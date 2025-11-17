//Automatic Promotion

public class Test2 {

	public static void main(String[] args) {

		byte b = 10;
		Parent p = new Parent();
		p.m1(b);
		

	}

}
//BSNLFD

class Parent {

//	public Parent(byte b) {
//
//		System.out.println("byte");
//
//	}

//	public void m1(short i) {
//
//		System.out.println("short");
//
//	}

	public void m1(int i) {

		System.out.println("int");

	}

	public void m1(char i) {

		System.out.println("char");

	}
}