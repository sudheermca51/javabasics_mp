package inheritance;

public class Son extends Father {//SubClass/ChildClass
	
	public void hobby() {
		System.out.println("Son's hobby is Playing Cricket");
	}
	public static void main(String[] args) {
		Son s1 = new Son();
		s1.hobby();//subclass method
		s1.profession();//superclass method
	}
	

}
