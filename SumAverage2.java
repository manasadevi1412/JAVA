class SumAverage2
{
	public static void main(String args[])
	{
		int sum=0;
		double average;
		final int LOWERBOUND=111;
		final int UPPERBOUND=8899;
		int i=LOWERBOUND;
		int count=0;
		do
		{
			sum+=i;
			i++;
			count++;
		
        }while(i<=UPPERBOUND);
		average=sum/count;
		System.out.println(sum);
        System.out.println(average);
	}
}
	