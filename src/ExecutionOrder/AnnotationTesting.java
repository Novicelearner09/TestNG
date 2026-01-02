package ExecutionOrder;
import org.testng.annotations.*;

public class AnnotationTesting {
	
	@Test
	public void actualTestOrMethod()
	{
		System.out.println("This is actual method, around we will work.");
	}
	
	@BeforeClass
	public void beforeClassAnnotationTestingClass()
	{
		System.out.println("This will run beforeClassAnnotationTestingClass Order -> 3");
	}
	
	@BeforeMethod
	public void beforeMethodAnnotation()
	{
		System.out.println("This will run before actual Method Order -> 4");
	}
	
	@AfterMethod
	public void afterMethodAnnotation()
	{
		System.out.println("This will run after actual method order -> 6");
	}
	
	@AfterClass
	public void afterClassAnnotation()
	{
		System.out.println("This will run after the complete class AnnotationTesting class Order -> 7");
	}
	
	@AfterTest
	public void afterTestAnnotation()
	{
		System.out.println("This will run in last 2nd position -> Order -> 8");
	}
	
	@AfterSuite
	public void afterSuiteAnnotation()
	{
		System.out.println("Final execution but from testingAnnotation class Order -> 9");
	}

}
