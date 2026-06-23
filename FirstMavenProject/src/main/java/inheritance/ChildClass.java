package inheritance;

public class ChildClass extends ParentClass{

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		ChildClass c = new ChildClass();
				c.Parent1();
		        c.Child1(5, 20);
	}	
		public void Child1(int a, int b)
		{
		int sum = a + b;
		System.out.println(sum);
		}
	

}
