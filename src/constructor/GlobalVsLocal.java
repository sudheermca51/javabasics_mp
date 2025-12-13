package constructor;

public class GlobalVsLocal {
	
	int i=10;//global variable
	int j =50;
	
	void m1() 
	{
		 int i=20;//local variable
		  j =40;
	}
	GlobalVsLocal(int i)
	{
		this.i=i;
	}
	
	public static void main(String[] args) {
		
		GlobalVsLocal obj=new GlobalVsLocal(60);
		 
		System.out.println(obj.i);
		
		System.out.println(obj.j);
		obj.m1();
		
		System.out.println(obj.j);

	}

}
