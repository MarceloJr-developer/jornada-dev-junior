import java.util.HashSet;
import java.util.Set;

public class Main {
	public static void main(String[] args) {
		Set<Produto> set = new HashSet<>();
		set.add(new Produto("Bourbon", 10, 5));
		System.out.println(set.contains(new Produto("Bourbon", 3, 5)));
		set.add(new Produto("Bourbon", 3, 5));
		System.out.println(set.size());
	}
}
