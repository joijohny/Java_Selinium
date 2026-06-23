package superkeyword;

public class childclass extends parentclass {
	
	public childclass(int a, int b) 
	{
		super(12,11);
		int sum = a + b;
		System.out.println(sum);
		
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		childclass c = new childclass(8,10);

	}

}
