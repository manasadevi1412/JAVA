class FactorialNum
{
   public static void main(String args[])
   {
	   long num=13;
	    long fact=1;
	   while(num>0){
		   fact*=num;
		   num--;
	   }
	   System.out.println(fact);
   }
}   