class SumAverage1
{
	public static void main(String args[])
	{
		float sum=0;
		double average;
		final int LOWERBOUND=1;
		final int UPPERBOUND=100;
		int i=LOWERBOUND;
		do
		{
			sum+=i;
			i++;
		
        }while(i<=UPPERBOUND);
		average=sum/UPPERBOUND;
		System.out.println(sum);
        System.out.println(average);
	}
}
	