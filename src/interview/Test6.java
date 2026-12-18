package interview;

@FunctionalInterface
interface FunctionalInf{
	public abstract int doSum(int a, int b);
}

public class Test6 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		FunctionalInf funInf=(a,b)->{return a+b;};
		int result=funInf.doSum(5,6);
		System.out.println(result);
	}

}
