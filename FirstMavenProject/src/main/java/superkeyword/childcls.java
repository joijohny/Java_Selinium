package superkeyword;

public class childcls extends parentcls {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		childcls c = new childcls();
		c.parent1(5, 4);

	}
	
	public void parent1(int a, int b) 
	{
		super.parent1(8, 10);
		int sum = a + b;
		System.out.println(sum);
		
	}

}
