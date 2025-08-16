import java.util.Scanner;

public class Fibonacci {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int first = input.nextInt();
        int second = input.nextInt();
        int limit = input.nextInt();
        System.out.print(first + " " + second + " ");
        int sum = 0;

        for(int i=2; i<limit; i++) {
            sum = first + second;
            first = second;
            second = sum;
            System.out.print(sum + " ");
        }
    }

}
