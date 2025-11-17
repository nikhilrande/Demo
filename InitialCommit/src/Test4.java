
public class Test4 {

	public static void main(String[] args) {

		Calculator1 calculator1 = new Calculator1();
		calculator1.name();

	}

}

class Calculator1 {

	void name() {

		try {
			System.out.println("Statement 1");
			System.out.println(10 / 0);
		} catch (Exception e) {
			System.out.println("Statement 2");
		} finally {
			System.out.println("Statement 3");
		}

	}

}