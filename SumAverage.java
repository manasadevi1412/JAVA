class SumAverage
{
	public static void main(String args[])
	{
		int sum=0;
		int count=0;
		double average;
		final int LOWERBOUND=111;
		final int UPPERBOUND=8899;
		for(int i=LOWERBOUND;i<=UPPERBOUND;i++)
		{	
			sum+=i;
			count++;
		
        }
		average=sum/count;
		System.out.println(sum);
        System.out.println(average);
		System.out.println(count);
	}
}