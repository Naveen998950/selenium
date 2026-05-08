package selenium.selenium;


interface FirstInterface {
	  public void myMethod(); // interface method
	}

	interface SecondInterface {
	  public void myOtherMethod(); // interface method
	}

class Demo implements FirstInterface,SecondInterface {

	@Override
	public void myOtherMethod() {
		// TODO Auto-generated method stub
		System.out.println("Text here");
		
	}

	@Override
	public void myMethod() {
		System.out.println("Text here ok");
		// TODO Auto-generated method stub
		
	}

}
class main{
	public static void  main(String[] args) {
		
	
	Demo myDemo=new Demo();
	myDemo.myOtherMethod();
	}
}
