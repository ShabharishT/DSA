import java.util.Scanner;

public class Factorial {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int numb = input.nextInt();
        int res = factorial(numb);
        System.out.println(res);
        res = recursion(numb);
        System.out.println("recursion " + res);
    }

    static int factorial(int numb) {
        for(int i = numb - 1; i > 1; i--) {
            numb = numb * i;
        }
        return numb;
    }

    static int recursion(int numb) {
        if(numb == 0)
            return 1;
        else
            return numb * recursion(numb-1);
    }
}
