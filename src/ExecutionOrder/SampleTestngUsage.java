package ExecutionOrder;
import org.testng.annotations.*;

public class SampleTestngUsage {
	
	@BeforeTest
	public void beforeTest()
	{
		System.out.println("From beforeTest annotation in --> sampletestngUsage class  Order -> 2");
	}
	
	@BeforeSuite
	public void beforeSuite()
	{
		System.out.println("From beforeSuite annotation in --> sampletestngUsage class  Order -> 1");
	}

}
