class simple_interest
{
	public static void main(String[] args)
	{
		int p=10000;
		int r=10;
		int t=10;
		int si;
		
		System.out.println("your Principal amount : "+p);
		System.out.println("your Loan Interest Rate : "+r);
		System.out.println("your Time Duration : "+t);
		
		si=(p*r*t)/100;
		System.out.println("your Simple Interest : "+si);
		System.out.println("your Total Interest : "+si);
		System.out.println("your Total Payable Amount : "+(si+p));
		
	}
}

//SI = (P × R × T) / 100
//Principal// Rate //Time //Simple Interest