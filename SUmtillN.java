import java.util.Scanner;
public class SUmtillN {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter a number to calculate the sum from 1 to that number:");
        int n = scanner.nextInt();
        int sum = 0;

        for (int i = 1; i <= n; i++) {
            sum += i;
        }

        System.out.println("The sum from 1 to " + n + " is: " + sum);
        scanner.close();
    }
}
