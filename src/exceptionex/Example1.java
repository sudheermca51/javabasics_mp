package exceptionex;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

public class Example1 {


	public static void main(String[] args) throws InterruptedException  {
		
		
	
		Thread.sleep(2000);
	  
	  String s1 ="12.34$";
	  Double d = Double.parseDouble(s1.replace("$", ""));
	  Integer i = Integer.parseInt(s1.replace("$", ""));
	  
	  System.out.println(d);

	  int a=10;
	  int b=0;
	  System.out.println(a/b);
	  
		File f=null;
		FileInputStream fis=null;
		try 
		{	  
			f = new File("E://MyFile.txt");
			f.canExecute();
			f.createNewFile();
			 fis = new FileInputStream(f);
			
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		finally
		{
			try {
				if(fis!=null)
				{
					fis.close();
				}
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
 



		try 
		{
			String s=null;
			System.out.println(s.length());
		}
		catch(NullPointerException e)
		{
			System.out.println("Exception caught"+e.getMessage());
		}
		finally
		{
			//close the resources
			//data base connection to null
			System.out.println("Finally block executed");
		}
		System.out.println("Hello");

		}


	}
}
