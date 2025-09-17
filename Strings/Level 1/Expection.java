public class Expection
{
public static void main(String[]args)
{
    String number=null;
	String name="samse";
	System.out.println(name.length());
	//if(number==2)
	//{   
//System.out.println("exception creating");
	//   throw new NullPointerException();
	 
	//}
	/*try
	{
		System.out.println(number.length());
	}
	catch(ArithmeticException e)
	{
		System.out.println(e.getMessage());
	}
	catch(Exception e)
	{
		System.out.println(e.getMessage());
	}
	finally
	{
		System.out.println("done");
	}
	System.out.println("call method : ");*/
	call();
	
		
}
public static void call()
{  

	
	try{
		bearGrills();
	}
	catch(Exception e)
	{
		System.out.println("caught");
		 System.out.println(e.getMessage());
	}
}
public static void bearGrills() 
{
	System.out.println("bearGrills  method ");
	
	adventure();
}
public static void adventure() 
{
	
	 System.out.println("adventure");  
	 throw new NullPointerException();
	 
}

}