package hierarchical;

public class Daughter extends Father //inheritance
{

	public static void main(String[] args)
	{
		// TODO Auto-generated method stub
		Daughter d = new Daughter();
		d.father1();
		d.daughter1(11, 3);

	}
    public void daughter1(int a, int b) 
    {
    	
    	   int sum = a + b;
    	   System.out.println(sum);
    	
    }
}
