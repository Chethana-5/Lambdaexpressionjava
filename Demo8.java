package lambda;
import java.util.function.Consumer;

public class Demo8 {
		public static void main(String[] args) {
			Consumer <String> s=name->System.out.println("This is session named as "+name);
			s.accept("TAP");
		}

	}


