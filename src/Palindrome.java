import java.util.Scanner;

public class Palindrome {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        String inputString = input.next();
        Integer inputNumb = input.nextInt();

        char[] chArr = inputString.toCharArray();
        String outArr = "";
        for(int i=chArr.length-1; i>=0; i--) {
            outArr+=chArr[i];
        }
        System.out.println("Reversed string " + outArr);

        int reverse=0;
        while (inputNumb>0) {
            reverse = reverse*10 + inputNumb%10;
            inputNumb = inputNumb/10;
        }
        System.out.println("Reversed Number " + reverse);
    }
}
