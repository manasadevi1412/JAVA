class Squares
{
	public static void main(String args[])
	{
		int sum=0;
		int product=1;
		final int LOWERBOUND=1;
		final int UPPERBOUND=100;
		for(int i=LOWERBOUND;i<=UPPERBOUND;i++)
		{	
			product=i*i;
			sum+=product;
		
        }
		System.out.println(sum);
		
	}
}