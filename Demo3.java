package lambda;
@FunctionalInterface
interface Messages{
	void show();
}

public class Demo3 {
		public static void main(String[] args) {
			Messages m=new Messages() {
			    public void show() {
				   System.out.println("i am chethana");
			    }
			};
			m.show();
			
		}

	}
