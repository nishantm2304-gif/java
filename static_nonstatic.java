class static_nonstatic
{
	public static void main()
	{
		static_nonstatic obj=new static_nonstatic();
		obj.nonstatic1();
		nonstatic2();
	}
	void nonstatic1()
	{
		System.out.println("i am first non static member");
	}
	static void nonstatic2()
	{
		System.out.println("i am second non static member");
	}
	
}