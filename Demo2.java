package lambda;
interface calculator{
	int multiply(int a,int b);
}
public class Demo2 {
	
public class demo3{
	public static void main(String[] args) {
		calculator c=(a,b)->a*b;
		System.out.println(c.multiply(10,10));
	}

}
}
