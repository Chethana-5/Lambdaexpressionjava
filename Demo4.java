package lambda;
@FunctionalInterface
interface Messagess{
	void show();
}

public class Demo4 {
		public static void main(String[] args) {
			Messagess m=()-> {
				   System.out.println("i am chethana");
			};
			m.show();
			
		}

	}


