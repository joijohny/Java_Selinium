package superkeyword;

public class child extends parent {
	
	int a = 10;

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		child c = new child();
		c.child1();

	}
	
	public void child1() {
		System.out.println(a);
		System.out.println(super.a);
	}

}
