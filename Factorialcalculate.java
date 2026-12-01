import java.util.Scanner;
public class Factorialcalculate {
	public static void main(String[] args) {
		try (Scanner scanner = new Scanner(System.in)) {
			int n = scanner.nextInt();
			if (n < 0) {
				System.out.println("Factorial is not defined for negative numbers.");
				return;
			}
			long factorial = 1;
			for (int i = 2; i <= n; i++) {
				factorial *= i;
			}
			System.out.println(factorial);
		}
	}
}