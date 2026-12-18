package interview;

class Singleton{
	public static Singleton instance;
	
	private Singleton() {}
	
	public static Singleton getInstance() {
		if(instance==null) {
			instance=new Singleton();
			
		}
		return instance;
		
	}
}

public class Test5 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Singleton obj=Singleton.getInstance();
		System.out.println(obj);
		
		Singleton obj1=Singleton.getInstance();
		System.out.println(obj1);
		
		System.out.println(Singleton.instance);

	}

}
