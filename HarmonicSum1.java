class HarmonicSum1
{
public static void main(String args[])
  {  
	 double HarmonicSum=0.0;
	 final int MAX_DENOMINATOR=100;
	 double sumR2L=0;
	 double  sumL2R=0;
	 double absdiff;
	 for(double denominator=1;denominator<=MAX_DENOMINATOR;++denominator)
	 {
	  sumL2R+=(1.0/denominator);
	  }
       System.out.println(sumL2R);
	 for(double denominator=1;denominator<=MAX_DENOMINATOR;--denominator)
	 {
	  sumR2L+=(1.0/denominator);
	  }
       System.out.println(sumL2R);
	   double absoluteDifference=Math.abs(sumL2R-sumR2L);
	   System.out.println(absoluteDifference);
   }
}   