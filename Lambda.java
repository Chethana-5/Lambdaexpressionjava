package lambda;
interface Message{
	void display(String name);
}
public class Lambda {
		public static void main(String[] args) {
			Message m=name->{
				System.out.println("Welcom to "+ name);
			};
			m.display("java");
		}
		

	}

