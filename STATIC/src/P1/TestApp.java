package P1;
class Test
{
	static
	{
		System.out.println("in static bloxk of test class");
	}
	public Test()
	{
		 System.out.println("constrcuote test");
	}
}
class Demo
{
	static
	{
		System.out.println("in static block of test Demo");
	}
	public Demo()
	{
		 System.out.println("constrcuote Demo");
	}
}
public class TestApp {
	static {
		System.out.println("static block of testApp");
	}
	public static void main(String[] args) throws ClassNotFoundException {
		System.out.println("Start of main");
		Demo d1 = new Demo();
		Demo d2	 = new Demo();
		Demo d3 = new Demo();
		try {
			Class.forName("p1.Test1");
			Class.forName("p1.Test");
			Class.forName("p1.Test");
			Class.forName("p1.Demo");
		}catch(ClassNotFoundException e)
		{
			System.out.println("seems not not looded properly");
			throw e;
		}	
		System.out.println("End of main");
	}

}
