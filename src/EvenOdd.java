import java.util.Scanner;

public class EvenOdd {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int input = in.nextInt();

        if(input%2 == 0) {
            System.out.println(input + " is an even number");
        } else {
            System.out.println(input + " is an odd number");
        }
        int dummy = input;
        while (dummy >= 0) {
            dummy = dummy - 2;
            if(dummy == 0) {
                System.out.println(input + " is an even number");
                return;
            }
        }
        System.out.println(input + " is an odd number");
    }
}
